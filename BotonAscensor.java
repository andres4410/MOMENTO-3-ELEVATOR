// Boton interior del ascensor - sirve para seleccionar el piso de destino
public class BotonAscensor extends Boton {

    private int pisoDestino;

    public BotonAscensor(int pisoDestino) {
        super();
        this.pisoDestino = pisoDestino;
    }

    @Override
    public void presionar() {
        System.out.println(">>> Boton INTERIOR: destino piso " + pisoDestino + " seleccionado.");
        super.presionar();
    }

    public int getPisoDestino() {
        return pisoDestino;
    }
}
