// Clase que representa la puerta - tanto del ascensor como de cada piso
// tiene sensor de obstaculo y modo de mantener abierta
public class Puerta {

    private boolean estaAbierta;
    private boolean hayObstaculo;    // sensor que detecta si algo bloquea el cierre
    private boolean mantenerAbierta; // se activa cuando el usuario presiona ese boton especial

    public Puerta() {
        this.estaAbierta = false;
        this.hayObstaculo = false;
        this.mantenerAbierta = false;
    }

    public void abrir() {
        estaAbierta = true;
        System.out.println("    [PUERTA] Abierta.");
    }

    // intento cerrar, pero primero reviso los sensores
    public boolean cerrar() {
        if (hayObstaculo) {
            System.out.println("    [PUERTA] No se cierra - hay un obstaculo detectado!");
            return false;
        }
        if (mantenerAbierta) {
            System.out.println("    [PUERTA] No se cierra - usuario solicito mantenerla abierta.");
            return false;
        }
        estaAbierta = false;
        System.out.println("    [PUERTA] Cerrada.");
        return true;
    }

    // boton especial dentro del ascensor para no dejar cerrar la puerta
    public void activarMantenerAbierta() {
        mantenerAbierta = true;
        System.out.println("    [PUERTA] Modo 'mantener abierta' activado.");
    }

    public void desactivarMantenerAbierta() {
        mantenerAbierta = false;
        System.out.println("    [PUERTA] Modo 'mantener abierta' desactivado.");
    }

    // lo usa el sensor cuando detecta algo en el camino de la puerta
    public void setHayObstaculo(boolean hayObstaculo) {
        this.hayObstaculo = hayObstaculo;
        if (hayObstaculo) {
            System.out.println("    [SENSOR PUERTA] Obstaculo detectado!");
        } else {
            System.out.println("    [SENSOR PUERTA] Via libre, sin obstaculos.");
        }
    }

    public boolean isEstaAbierta()      { return estaAbierta; }
    public boolean isHayObstaculo()     { return hayObstaculo; }
    public boolean isMantenerAbierta()  { return mantenerAbierta; }
}
