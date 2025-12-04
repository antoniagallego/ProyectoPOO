package controlador;
import java.time.LocalDate;
import modelo.entidades.*;
import modelo.excepciones.*;
import persistencia.GestorDatos;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ControladorOrden {
    private GestorDatos gestorDatos;
    
    public ControladorOrden() {
        this.gestorDatos = GestorDatos.getInstancia();
    }
    
    public OrdenServicio crearOrden(Paciente paciente, List<Servicio> servicios, 
                               String nombreCreador, String cargoCreador) throws OrdenNoValidaException {
        System.out.println("\n=== CONTROLADOR: Iniciando creación de orden ===");
        
        if (paciente == null) {
            throw new OrdenNoValidaException("El paciente no puede ser nulo");
        }
        if (servicios == null || servicios.isEmpty()) {
            throw new OrdenNoValidaException("Debe seleccionar al menos un servicio");
        }
        
        // Obtener consecutivo
        int consecutivo = gestorDatos.getConsecutivos().get("orden");
        String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String consecutivoOrden = "ORD-" + fecha + "-" + String.format("%03d", consecutivo);
        
        System.out.println("Consecutivo generado: " + consecutivoOrden);
        
        // Crear orden
        OrdenServicio orden = new OrdenServicio(
            consecutivoOrden,
            LocalDateTime.now(),
            paciente,
            servicios,
            nombreCreador,
            cargoCreador
        );
        
        if (!orden.validarOrden()) {
            throw new OrdenNoValidaException("La orden no cumple con los requisitos mínimos");
        }
        
        // GUARDAR EN GESTOR DATOS
        System.out.println("Órdenes ANTES de agregar: " + gestorDatos.getOrdenes().size());
        gestorDatos.getOrdenes().add(orden);
        System.out.println("Órdenes DESPUÉS de agregar: " + gestorDatos.getOrdenes().size());
        
        // Agregar al paciente
        paciente.agregarOrden(orden);
        
        // Incrementar consecutivo
        gestorDatos.getConsecutivos().put("orden", consecutivo + 1);
        
        new Thread(() -> {
            try {
                System.out.println("💾 Intentando guardar datos en hilo separado...");
                gestorDatos.guardarDatos();
                System.out.println("✅ Datos guardados exitosamente en hilo separado");
            } catch (StackOverflowError e) {
                System.err.println("⚠ StackOverflowError al guardar - Se ignora en hilo separado");
                // NO HACER NADA - SOLO CONTINUAR
            } catch (Exception e) {
                System.err.println("⚠ Otro error al guardar: " + e.getMessage());
            }
        }).start();
        
        System.out.println("✅ CONTROLADOR: Orden creada (guardado en segundo plano)\n");
        
        return orden;
    }
    
    public OrdenServicio crearRemision(Paciente paciente, List<Servicio> servicios, 
                                      String nombreMedico, String ordenOrigenId) throws OrdenNoValidaException {
        OrdenServicio remision = crearOrden(paciente, servicios, nombreMedico, "MEDICO");
        remision.setEsRemision(true);
        remision.setOrdenAsociadaId(ordenOrigenId);
        
        // Guardar también en hilo separado
        new Thread(() -> {
            try {
                gestorDatos.guardarDatos();
            } catch (StackOverflowError e) {
                System.err.println("⚠ StackOverflow al guardar remisión");
            }
        }).start();
        
        return remision;
    }
    
    public List<OrdenServicio> obtenerOrdenesPaciente(String cedulaPaciente) {
        return gestorDatos.getOrdenes().stream()
            .filter(o -> o.getPaciente().getCedula().equals(cedulaPaciente))
            .toList();
    }
    
    public List<OrdenServicio> listarOrdenes() {
        List<OrdenServicio> ordenes = gestorDatos.getOrdenes();
        System.out.println("listarOrdenes() retornando: " + ordenes.size() + " órdenes");
        return ordenes;
    }
    
    public boolean existeOrdenDuplicada(Paciente paciente, List<Servicio> servicios) {
        LocalDate hoy = LocalDate.now();
        for (OrdenServicio orden : gestorDatos.getOrdenes()) {
            if (!orden.getPaciente().getCedula().equals(paciente.getCedula())) continue;
            if (!orden.getFechaHora().toLocalDate().equals(hoy)) continue;
            
            List<String> tiposOrden = orden.getServiciosSolicitados().stream()
                                           .map(Servicio::getTipo)
                                           .sorted()
                                           .toList();
            List<String> tiposNueva = servicios.stream()
                                               .map(Servicio::getTipo)
                                               .sorted()
                                               .toList();
            if (tiposOrden.equals(tiposNueva)) {
                return true;
            }
        }
        return false;
    }
}