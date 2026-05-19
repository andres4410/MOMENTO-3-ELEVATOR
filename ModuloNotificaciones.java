import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

// Modulo que guarda el registro de actividad y lanza alertas cuando algo falla
// en la entrevista dijeron que habia que notificar al equipo de mantenimiento
public class ModuloNotificaciones {

    private List<String> registroActividad;
    private List<String> alertasFalla;
    private DateTimeFormatter formato;

    public ModuloNotificaciones() {
        this.registroActividad = new ArrayList<>();
        this.alertasFalla = new ArrayList<>();
        this.formato = DateTimeFormatter.ofPattern("HH:mm:ss");
    }

    private String ahora() {
        return LocalDateTime.now().format(formato);
    }

    // registro normal de movimientos y acciones del ascensor
    public void registrarActividad(String mensaje) {
        String entrada = "[" + ahora() + "] " + mensaje;
        registroActividad.add(entrada);
        System.out.println("  (LOG) " + entrada);
    }

    // cuando algo falla se registra y se "notifica" al equipo de mantenimiento
    public void enviarAlertaFalla(String componente, String descripcion) {
        String alerta = "[" + ahora() + "] FALLA - " + componente + ": " + descripcion;
        alertasFalla.add(alerta);
        System.out.println("  !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
        System.out.println("  ALERTA: " + alerta);
        System.out.println("  >>> Notificando al equipo de mantenimiento...");
        System.out.println("  !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
    }

    public void mostrarHistorialActividad() {
        System.out.println("\n===== HISTORIAL DE ACTIVIDAD =====");
        if (registroActividad.isEmpty()) {
            System.out.println("  (vacio)");
        }
        for (String r : registroActividad) {
            System.out.println("  " + r);
        }
    }

    public void mostrarAlertas() {
        System.out.println("\n===== ALERTAS DE FALLA =====");
        if (alertasFalla.isEmpty()) {
            System.out.println("  Sin fallas registradas.");
        }
        for (String a : alertasFalla) {
            System.out.println("  " + a);
        }
    }

    public List<String> getRegistroActividad() { return registroActividad; }
    public List<String> getAlertasFalla()      { return alertasFalla; }
}
