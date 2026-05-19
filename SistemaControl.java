import java.util.ArrayList;
import java.util.List;

// Esta es la clase que coordina todo: el ascensor, los pisos y las notificaciones
// es como el cerebro del sistema
public class SistemaControl {

    private Ascensor ascensor;
    private List<Piso> pisos;
    private ModuloNotificaciones notificaciones;

    public SistemaControl(int cantidadPisos) {
        this.ascensor = new Ascensor(cantidadPisos);
        this.pisos = new ArrayList<>();
        this.notificaciones = new ModuloNotificaciones();

        // creo todos los pisos con sus botones correspondientes
        // el primero solo tiene SUBIR, el ultimo solo BAJAR
        for (int i = 1; i <= cantidadPisos; i++) {
            boolean puedeSubir = (i < cantidadPisos);
            boolean puedeBajar = (i > 1);
            pisos.add(new Piso(i, puedeSubir, puedeBajar));
        }

        notificaciones.registrarActividad("Sistema iniciado con " + cantidadPisos + " pisos.");
    }

    // alguien en un piso presiona el boton para llamar al ascensor
    public void llamarAscensorDesdePiso(int numeroPiso, String direccion) {
        if (numeroPiso < 1 || numeroPiso > pisos.size()) {
            System.out.println("[SISTEMA] Numero de piso invalido.");
            return;
        }

        Piso piso = pisos.get(numeroPiso - 1);
        BotonPiso boton = piso.presionarBoton(direccion);

        if (boton == null) return;

        if (boton.isEstaFuncionando()) {
            ascensor.agregarSolicitud(numeroPiso);
            notificaciones.registrarActividad("Solicitud de " + direccion
                    + " registrada desde piso " + numeroPiso + ".");
        } else {
            // el boton esta roto, hay que avisar
            notificaciones.enviarAlertaFalla(
                "BOTON PISO " + numeroPiso,
                "El boton de " + direccion + " no responde."
            );
        }
    }

    // alguien dentro del ascensor selecciona a que piso ir
    public void seleccionarPisoDesdeAscensor(int pisoDestino) {
        System.out.println("\n[INTERIOR] Seleccionando destino: piso " + pisoDestino);
        ascensor.presionarBotonInterior(pisoDestino);
        notificaciones.registrarActividad("Piso " + pisoDestino
                + " seleccionado desde el interior del ascensor.");
    }

    // procesa todas las solicitudes hasta que no quede ninguna
    public void procesarSolicitudes() {
        System.out.println("\n========== PROCESANDO SOLICITUDES ==========");

        // pongo un limite de iteraciones para evitar ciclos infinitos
        int maxIteraciones = 50;
        int iteracion = 0;

        while (!ascensor.getSolicitudesPendientes().isEmpty() && iteracion < maxIteraciones) {

            ascensor.moverAlSiguientePiso();
            notificaciones.registrarActividad("Ascensor llego al piso " + ascensor.getPisoActual() + ".");

            // tambien abro la puerta del piso en el que paro
            Piso pisoCurrent = pisos.get(ascensor.getPisoActual() - 1);
            pisoCurrent.getPuerta().abrir();
            pisoCurrent.apagarBotones();

            System.out.println("    [ESPERA] Usuarios entrando/saliendo...");

            // intento cerrar las puertas (puede fallar si hay sensor activo)
            boolean puertoAscensorCerrado = ascensor.cerrarPuertas();
            pisoCurrent.getPuerta().cerrar();

            if (!puertoAscensorCerrado) {
                notificaciones.enviarAlertaFalla(
                    "PUERTA ASCENSOR PISO " + ascensor.getPisoActual(),
                    "No se pudo cerrar la puerta."
                );
            }

            iteracion++;
        }

        System.out.println("============================================\n");
    }

    // simula que un boton de piso se daño - util para probar alertas
    public void simularFallaBoton(int numeroPiso, String direccion) {
        Piso piso = pisos.get(numeroPiso - 1);
        for (BotonPiso boton : piso.getBotones()) {
            if (boton.getDireccionSolicitada().equals(direccion)) {
                boton.setEstaFuncionando(false);
                notificaciones.enviarAlertaFalla(
                    "BOTON PISO " + numeroPiso,
                    "Falla simulada en boton de " + direccion + "."
                );
            }
        }
    }

    // activa el boton especial de mantener puerta abierta
    public void mantenerPuertaAbierta() {
        System.out.println("[INTERIOR] Boton 'mantener puerta abierta' presionado.");
        ascensor.activarMantenerPuertaAbierta();
        notificaciones.registrarActividad("Usuario solicito mantener puerta abierta.");
    }

    // simula que el sensor de la puerta detecto un obstaculo
    public void reportarObstaculoEnPuerta(boolean hayObstaculo) {
        ascensor.getPuerta().setHayObstaculo(hayObstaculo);
        if (hayObstaculo) {
            notificaciones.enviarAlertaFalla(
                "SENSOR PUERTA",
                "Obstaculo detectado, puerta bloqueada."
            );
        } else {
            notificaciones.registrarActividad("Obstaculo removido, puerta libre.");
        }
    }

    public void mostrarEstado() {
        System.out.println("\n--- Estado actual ---");
        System.out.println("  Piso:        " + ascensor.getPisoActual());
        System.out.println("  Direccion:   " + ascensor.getDireccion());
        System.out.println("  Pendientes:  " + ascensor.getSolicitudesPendientes());
        System.out.println("---------------------");
    }

    public void mostrarReportes() {
        notificaciones.mostrarHistorialActividad();
        notificaciones.mostrarAlertas();
    }

    // getters por si se necesita acceder desde Main
    public Ascensor getAscensor()                    { return ascensor; }
    public List<Piso> getPisos()                     { return pisos; }
    public ModuloNotificaciones getNotificaciones()  { return notificaciones; }
}
