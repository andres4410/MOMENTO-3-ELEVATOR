import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Clase principal del ascensor: maneja el movimiento, los botones interiores y las puertas
public class Ascensor {

    private int pisoActual;
    private String direccion;       // "SUBIENDO", "BAJANDO" o "PARADO"
    private boolean enFuncionamiento;
    private Puerta puerta;
    private List<BotonAscensor> botonesInteriores;
    private List<Integer> solicitudesPendientes; // pisos que el ascensor debe visitar

    public Ascensor(int totalPisos) {
        this.pisoActual = 1; // siempre arranca en piso 1
        this.direccion = "PARADO";
        this.enFuncionamiento = true;
        this.puerta = new Puerta();
        this.botonesInteriores = new ArrayList<>();
        this.solicitudesPendientes = new ArrayList<>();

        // genero un boton interior por cada piso
        for (int i = 1; i <= totalPisos; i++) {
            botonesInteriores.add(new BotonAscensor(i));
        }
    }

    // cuando un usuario dentro del ascensor selecciona un piso
    public void presionarBotonInterior(int piso) {
        if (piso < 1 || piso > botonesInteriores.size()) {
            System.out.println("    [!] Ese piso no existe.");
            return;
        }
        botonesInteriores.get(piso - 1).presionar();
        agregarSolicitud(piso);
    }

    // agrego el piso a la cola si no esta ya y si no es donde estoy
    public void agregarSolicitud(int piso) {
        if (!solicitudesPendientes.contains(piso) && piso != pisoActual) {
            solicitudesPendientes.add(piso);
            System.out.println("    [COLA] Piso " + piso + " agregado a solicitudes pendientes.");
        }
    }

    // calcula el siguiente piso a visitar usando logica tipo SCAN (algoritmo del ascensor)
    // si va subiendo, atiende primero los pisos de arriba antes de dar vuelta
    public void moverAlSiguientePiso() {
        if (solicitudesPendientes.isEmpty()) {
            direccion = "PARADO";
            System.out.println("[ASCENSOR] Sin solicitudes. Quieto en piso " + pisoActual + ".");
            return;
        }

        int siguiente = calcularSiguientePiso();
        System.out.println("\n[ASCENSOR] Moviendose del piso " + pisoActual
                + " al piso " + siguiente + " (" + direccion + ")");

        pisoActual = siguiente;
        solicitudesPendientes.remove(Integer.valueOf(pisoActual));

        // apago el boton interior del piso al que llegue
        botonesInteriores.get(pisoActual - 1).apagar();

        abrirPuertas();
    }

    // decide cual es el siguiente piso segun la direccion actual
    private int calcularSiguientePiso() {
        List<Integer> pisosArriba = new ArrayList<>();
        List<Integer> pisosAbajo  = new ArrayList<>();

        for (int p : solicitudesPendientes) {
            if (p > pisoActual) pisosArriba.add(p);
            else                pisosAbajo.add(p);
        }

        if (direccion.equals("SUBIENDO") || direccion.equals("PARADO")) {
            if (!pisosArriba.isEmpty()) {
                direccion = "SUBIENDO";
                return Collections.min(pisosArriba); // el mas cercano hacia arriba
            } else {
                // no hay mas hacia arriba, doy vuelta
                direccion = "BAJANDO";
                return Collections.max(pisosAbajo);
            }
        } else { // BAJANDO
            if (!pisosAbajo.isEmpty()) {
                return Collections.max(pisosAbajo); // el mas cercano hacia abajo
            } else {
                // no hay mas hacia abajo, doy vuelta
                direccion = "SUBIENDO";
                return Collections.min(pisosArriba);
            }
        }
    }

    public void abrirPuertas() {
        System.out.println("[ASCENSOR] Llegando a piso " + pisoActual + " - abriendo puertas.");
        puerta.abrir();
    }

    public boolean cerrarPuertas() {
        return puerta.cerrar();
    }

    public void activarMantenerPuertaAbierta() {
        puerta.activarMantenerAbierta();
    }

    public void desactivarMantenerPuertaAbierta() {
        puerta.desactivarMantenerAbierta();
    }

    public int getPisoActual()                      { return pisoActual; }
    public String getDireccion()                    { return direccion; }
    public boolean isEnFuncionamiento()             { return enFuncionamiento; }
    public void setEnFuncionamiento(boolean v)      { this.enFuncionamiento = v; }
    public Puerta getPuerta()                       { return puerta; }
    public List<Integer> getSolicitudesPendientes() { return solicitudesPendientes; }
}
