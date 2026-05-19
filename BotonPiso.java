// Boton que va en cada piso del edificio
// puede ser de SUBIR o de BAJAR segun donde este ubicado
public class BotonPiso extends Boton {

    private int numeroPiso;
    private String direccionSolicitada; // "SUBIR" o "BAJAR"

    public BotonPiso(int numeroPiso, String direccionSolicitada) {
        super(); // llamo al constructor del padre
        this.numeroPiso = numeroPiso;
        this.direccionSolicitada = direccionSolicitada;
    }

    // sobreescribo el metodo presionar para mostrar info del piso
    @Override
    public void presionar() {
        System.out.println(">>> Boton PISO " + numeroPiso
                + " [" + direccionSolicitada + "] presionado.");
        super.presionar();
    }

    public int getNumeroPiso() {
        return numeroPiso;
    }

    public String getDireccionSolicitada() {
        return direccionSolicitada;
    }
}
