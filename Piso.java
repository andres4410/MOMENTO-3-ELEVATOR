import java.util.ArrayList;
import java.util.List;

// Representa cada piso del edificio
// tiene su propia puerta y los botones que le correspondan
public class Piso {

    private int numero;
    private Puerta puerta;
    private List<BotonPiso> botones;

    // el primer piso solo tiene SUBIR, el ultimo solo BAJAR, los del medio tienen ambos
    public Piso(int numero, boolean tieneBotonSubir, boolean tieneBotonBajar) {
        this.numero = numero;
        this.puerta = new Puerta();
        this.botones = new ArrayList<>();

        if (tieneBotonSubir) {
            botones.add(new BotonPiso(numero, "SUBIR"));
        }
        if (tieneBotonBajar) {
            botones.add(new BotonPiso(numero, "BAJAR"));
        }
    }

    // busca el boton de la direccion pedida y lo presiona
    public BotonPiso presionarBoton(String direccion) {
        for (BotonPiso boton : botones) {
            if (boton.getDireccionSolicitada().equals(direccion)) {
                boton.presionar();
                return boton;
            }
        }
        System.out.println("    [!] No existe boton de " + direccion + " en piso " + numero);
        return null;
    }

    // apaga todos los botones del piso cuando el ascensor llega
    public void apagarBotones() {
        for (BotonPiso boton : botones) {
            boton.apagar();
        }
    }

    public int getNumero()             { return numero; }
    public Puerta getPuerta()          { return puerta; }
    public List<BotonPiso> getBotones(){ return botones; }
}
