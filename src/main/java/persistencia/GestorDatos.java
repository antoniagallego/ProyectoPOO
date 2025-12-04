package persistencia;
import modelo.entidades.*;
import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

public class GestorDatos {
    private static GestorDatos instancia;
    private List<Paciente> pacientes;
    private List<Medico> medicos;
    private List<FacturadorAdministrativo> facturadores;
    private List<Servicio> servicios;
    private List<OrdenServicio> ordenes;
    private List<HistoriaClinica> historias;
    private Map<String, Integer> consecutivos;
    private Gson gson;
    private final String ARCHIVO_DATOS = "data/datos.json";

    private GestorDatos() {
        System.out.println("\n========================================");
        System.out.println("🔧 CREANDO INSTANCIA DE GestorDatos");
        System.out.println("========================================");
        
        // Inicializar listas vacías
        pacientes = new ArrayList<>();
        medicos = new ArrayList<>();
        facturadores = new ArrayList<>();
        servicios = new ArrayList<>();
        ordenes = new ArrayList<>();
        historias = new ArrayList<>();
        consecutivos = new HashMap<>();
        consecutivos.put("orden", 1);
        consecutivos.put("historia", 1);
        consecutivos.put("paciente", 1);
        
        // Configurar Gson
        GsonBuilder builder = new GsonBuilder();
        builder.registerTypeAdapter(LocalDate.class, new LocalDateAdapter());
        builder.registerTypeAdapter(LocalDateTime.class, new LocalDateTimeAdapter());
        builder.setPrettyPrinting();
        gson = builder.create();
        
        // Mostrar ruta absoluta del archivo
        File archivo = new File(ARCHIVO_DATOS);
        System.out.println("📁 Ruta del archivo JSON:");
        System.out.println("   Relativa: " + ARCHIVO_DATOS);
        System.out.println("   Absoluta: " + archivo.getAbsolutePath());
        System.out.println("   ¿Existe?: " + archivo.exists());
        
        cargarDatos();
        
        // Solo inicializar si NO hay datos
        if (servicios.isEmpty()) {
            System.out.println("\nNo hay servicios, inicializando datos por defecto...");
            inicializarDatos();
            guardarDatos();
        } else {
            System.out.println("\n✅ DATOS CARGADOS:");
            System.out.println("   Pacientes: " + pacientes.size());
            System.out.println("   Médicos: " + medicos.size());
            System.out.println("   Órdenes: " + ordenes.size());
            System.out.println("   Servicios: " + servicios.size());
            System.out.println("   #️⃣ Consecutivo orden: " + consecutivos.get("orden"));
        }
        
        System.out.println("========================================\n");
    }

    public static GestorDatos getInstancia() {
        if (instancia == null) {
            instancia = new GestorDatos();
        }
        return instancia;
    }

    private void inicializarDatos() {
        // Crear servicios predefinidos
        servicios.add(new Servicio("SRV001", "Medicina General", "MEDICINA_GENERAL", "Consulta médica general", false));
        servicios.add(new Servicio("SRV002", "Dermatología", "DERMATOLOGIA", "Consulta dermatológica", true));
        servicios.add(new Servicio("SRV003", "Consulta Externa", "CONSULTA_EXTERNA", "Consulta médica externa", true));
        servicios.add(new Servicio("SRV004", "Ortopedia", "ORTOPEDIA", "Consulta ortopédica", true));
        servicios.add(new Servicio("SRV005", "Vacunación", "VACUNACION", "Servicio de vacunación", false));
        servicios.add(new Servicio("SRV006", "Fisioterapia", "FISIOTERAPIA", "Sesión de fisioterapia", false));
        servicios.add(new Servicio("SRV007", "Psicología", "PSICOLOGIA", "Consulta psicológica", true));
        servicios.add(new Servicio("SRV008", "Medicina Interna", "MEDICINA_INTERNA", "Consulta de medicina interna", true));

        // Crear usuarios de ejemplo
        medicos.add(new Medico("MED001", "Dr. Juan Pérez", "10001", "MEDICINA_GENERAL", "RM-12345", "medico123", "3001234567"));
        medicos.add(new Medico("MED002", "Dra. María González", "10002", "DERMATOLOGIA", "RM-12346", "medico123", "3001234568"));
        
        facturadores.add(new FacturadorAdministrativo("FAC001", "Ana Rodríguez", "20001", "Facturadora", "admin123"));
    }

    public void guardarDatos() {
        System.out.println("\n GUARDANDO DATOS ");
        
        try {
            // Crear directorio
            File directorio = new File("data");
            if (!directorio.exists()) {
                boolean creado = directorio.mkdirs();
                System.out.println("Directorio 'data' creado: " + creado);
            }

            // Preparar datos
            Map<String, Object> datos = new HashMap<>();
            datos.put("pacientes", pacientes);
            datos.put("medicos", medicos);
            datos.put("facturadores", facturadores);
            datos.put("servicios", servicios);
            datos.put("ordenes", ordenes);
            datos.put("historias", historias);
            datos.put("consecutivos", consecutivos);

            System.out.println("CONTENIDO A GUARDAR:");
            System.out.println("   Pacientes: " + pacientes.size());
            System.out.println("   Médicos: " + medicos.size());
            System.out.println("   Facturadores: " + facturadores.size());
            System.out.println("   Servicios: " + servicios.size());
            System.out.println("   ⭐ ÓRDENES: " + ordenes.size() + " ⭐");
            System.out.println("   Historias: " + historias.size());
            System.out.println("   Consecutivo orden: " + consecutivos.get("orden"));
            
            // Mostrar órdenes en detalle
            if (!ordenes.isEmpty()) {
                System.out.println("\n   DETALLE DE ÓRDENES:");
                for (OrdenServicio orden : ordenes) {
                    System.out.println("      - " + orden.getConsecutivo() + " | " + 
                                     orden.getPaciente().getNombre());
                }
            }

            // Convertir a JSON
            String json = gson.toJson(datos);
            
            // Guardar archivo
            File archivo = new File(ARCHIVO_DATOS);
            System.out.println("\nGuardando en: " + archivo.getAbsolutePath());
            
            try (FileWriter writer = new FileWriter(archivo)) {
                writer.write(json);
                writer.flush(); // ⭐ FORZAR ESCRITURA
            }
            
            // Verificar que se guardó
            if (archivo.exists()) {
                long tamanio = archivo.length();
                System.out.println("ARCHIVO GUARDADO EXITOSAMENTE");
                System.out.println("   Tamaño: " + tamanio + " bytes");
                System.out.println("   Última modificación: " + new java.util.Date(archivo.lastModified()));
                
                // Verificar contenido (leer primeras líneas)
                try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
                    String primeraLinea = reader.readLine();
                    System.out.println("   Primera línea: " + (primeraLinea != null ? primeraLinea.substring(0, Math.min(50, primeraLinea.length())) + "..." : "vacío"));
                }
            } else {
                System.err.println("ERROR: El archivo NO se guardó");
            }
            
        } catch (IOException e) {
            System.err.println("ERROR CRÍTICO AL GUARDAR");
            System.err.println("Mensaje: " + e.getMessage());
            e.printStackTrace();
        }
        
        System.out.println("FIN GUARDADO\n");
    }

    @SuppressWarnings("unchecked")
    public void cargarDatos() {
        System.out.println("\nARGANDO DATOS");
        
        try {
            File archivo = new File(ARCHIVO_DATOS);
            System.out.println("Intentando cargar: " + archivo.getAbsolutePath());
            System.out.println("   ¿Existe?: " + archivo.exists());
            
            if (!archivo.exists()) {
                System.out.println("Archivo no existe, se usarán datos por defecto");
                return;
            }
            
            System.out.println("   Tamaño: " + archivo.length() + " bytes");

            // Leer archivo
            StringBuilder json = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
                String linea;
                while ((linea = reader.readLine()) != null) {
                    json.append(linea);
                }
            }
            
            System.out.println("   Caracteres leídos: " + json.length());

            // Parsear JSON
            Map<String, Object> datos = gson.fromJson(json.toString(), 
                new TypeToken<Map<String, Object>>(){}.getType());
            
            System.out.println("   JSON parseado correctamente");

            // Cargar cada lista
            if (datos.containsKey("pacientes")) {
                pacientes = gson.fromJson(gson.toJson(datos.get("pacientes")), 
                    new TypeToken<List<Paciente>>(){}.getType());
                System.out.println("Pacientes cargados: " + pacientes.size());
            }
            
            if (datos.containsKey("medicos")) {
                medicos = gson.fromJson(gson.toJson(datos.get("medicos")), 
                    new TypeToken<List<Medico>>(){}.getType());
                System.out.println("Médicos cargados: " + medicos.size());
            }
            
            if (datos.containsKey("facturadores")) {
                facturadores = gson.fromJson(gson.toJson(datos.get("facturadores")), 
                    new TypeToken<List<FacturadorAdministrativo>>(){}.getType());
                System.out.println("Facturadores cargados: " + facturadores.size());
            }
            
            if (datos.containsKey("servicios")) {
                servicios = gson.fromJson(gson.toJson(datos.get("servicios")), 
                    new TypeToken<List<Servicio>>(){}.getType());
                System.out.println("Servicios cargados: " + servicios.size());
            }
            
            if (datos.containsKey("ordenes")) {
                ordenes = gson.fromJson(gson.toJson(datos.get("ordenes")), 
                    new TypeToken<List<OrdenServicio>>(){}.getType());
                System.out.println("ÓRDENES CARGADAS: " + ordenes.size() + " ⭐");
                
                if (!ordenes.isEmpty()) {
                    System.out.println("\nDETALLE DE ÓRDENES CARGADAS:");
                    for (OrdenServicio orden : ordenes) {
                        System.out.println("      - " + orden.getConsecutivo());
                    }
                }
            }
            
            if (datos.containsKey("historias")) {
                historias = gson.fromJson(gson.toJson(datos.get("historias")), 
                    new TypeToken<List<HistoriaClinica>>(){}.getType());
                System.out.println("   ✅ Historias cargadas: " + historias.size());
            }
            
            if (datos.containsKey("consecutivos")) {
                consecutivos = gson.fromJson(gson.toJson(datos.get("consecutivos")), 
                    new TypeToken<Map<String, Integer>>(){}.getType());
                System.out.println("   ✅ Consecutivos cargados");
                System.out.println("      - orden: " + consecutivos.get("orden"));
            }
            
            System.out.println("✅ CARGA COMPLETADA");
            
        } catch (IOException e) {
            System.err.println("❌ Error de lectura: " + e.getMessage());
            e.printStackTrace();
        } catch (JsonSyntaxException e) {
            System.err.println("❌ Error parseando JSON: " + e.getMessage());
            e.printStackTrace();
        }
        
        System.out.println("📂📂📂 FIN CARGA 📂📂📂\n");
    }

    // Getters
    public List<Paciente> getPacientes() { return pacientes; }
    public List<Medico> getMedicos() { return medicos; }
    public List<FacturadorAdministrativo> getFacturadores() { return facturadores; }
    public List<Servicio> getServicios() { return servicios; }
    public List<OrdenServicio> getOrdenes() { return ordenes; }
    public List<HistoriaClinica> getHistorias() { return historias; }
    public Map<String, Integer> getConsecutivos() { return consecutivos; }
}

class LocalDateAdapter implements JsonSerializer<LocalDate>, JsonDeserializer<LocalDate> {
    @Override
    public JsonElement serialize(LocalDate date, java.lang.reflect.Type type, JsonSerializationContext context) {
        return new JsonPrimitive(date.toString());
    }

    @Override
    public LocalDate deserialize(JsonElement json, java.lang.reflect.Type type, JsonDeserializationContext context) {
        return LocalDate.parse(json.getAsString());
    }
}

class LocalDateTimeAdapter implements JsonSerializer<LocalDateTime>, JsonDeserializer<LocalDateTime> {
    @Override
    public JsonElement serialize(LocalDateTime dateTime, java.lang.reflect.Type type, JsonSerializationContext context) {
        return new JsonPrimitive(dateTime.toString());
    }

    @Override
    public LocalDateTime deserialize(JsonElement json, java.lang.reflect.Type type, JsonDeserializationContext context) {
        return LocalDateTime.parse(json.getAsString());
    }
}