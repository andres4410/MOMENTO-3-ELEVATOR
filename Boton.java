// Clase base para todos los botones del sistema
// De aqui heredan BotonPiso y BotonAscensor
public class Boton {

    protected boolean estaIluminado;
    protected boolean estaFuncionando;

    public Boton() {
        this.estaIluminado = false;
        this.estaFuncionando = true;
    }

    // cuando presionan el boton: se enciende y suena
    public void presionar() {
        if (!estaFuncionando) {
            System.out.println("    [!] El boton esta defectuoso, no responde.");
            return;
        }
        estaIluminado = true;
        System.out.println("    [LUZ] Boton iluminado.");
        emitirSonido();
    }

    // apago la luz cuando el ascensor ya atendio la solicitud
    public void apagar() {
        estaIluminado = false;
    }

    protected void emitirSonido() {
        System.out.println("    [SONIDO] *beep*");
    }

    public boolean isEstaIluminado() {
        return estaIluminado;
    }

    public boolean isEstaFuncionando() {
        return estaFuncionando;
    }

    public void setEstaFuncionando(boolean estaFuncionando) {
        this.estaFuncionando = estaFuncionando;
    }
}
