import java.util.Scanner;

// Clase principal - ahora con menu interactivo para que el usuario escriba el piso
public class Main {

    static Scanner scanner = new Scanner(System.in);
    static SistemaControl sistema;
    static int totalPisos;

    public static void main(String[] args) {

        System.out.println("============================================");
        System.out.println("     SISTEMA DE CONTROL DE ASCENSORES");
        System.out.println("============================================");

        // le pregunto al usuario cuantos pisos tiene el edificio
        totalPisos = leerEntero("Ingresa el numero de pisos del edificio: ", 2, 20);
        sistema = new SistemaControl(totalPisos);

        boolean corriendo = true;

        while (corriendo) {
            mostrarMenu();
            int opcion = leerEntero("Selecciona una opcion: ", 1, 7);

            switch (opcion) {
                case 1:
                    menuLlamarDesdePiso();
                    break;
                case 2:
                    menuSeleccionarPisoInterior();
                    break;
                case 3:
                    menuMantenerPuerta();
                    break;
                case 4:
                    menuObstaculo();
                    break;
                case 5:
                    sistema.mostrarEstado();
                    break;
                case 6:
                    sistema.mostrarReportes();
                    break;
                case 7:
                    System.out.println("\nCerrando sistema...");
                    sistema.mostrarReportes();
                    corriendo = false;
                    break;
            }
        }

        scanner.close();
    }

    static void mostrarMenu() {
        System.out.println("\n--------------------------------------------");
        System.out.println("  MENU PRINCIPAL");
        System.out.println("--------------------------------------------");
        System.out.println("  1. Llamar ascensor desde un piso");
        System.out.println("  2. Seleccionar piso desde el interior");
        System.out.println("  3. Activar/desactivar 'mantener puerta abierta'");
        System.out.println("  4. Reportar obstaculo en puerta");
        System.out.println("  5. Ver estado del ascensor");
        System.out.println("  6. Ver reportes y alertas");
        System.out.println("  7. Salir");
        System.out.println("--------------------------------------------");
    }

    // opcion 1: alguien en un piso llama el ascensor
    static void menuLlamarDesdePiso() {
        int piso = leerEntero("Desde que piso llamas el ascensor? (1 - " + totalPisos + "): ", 1, totalPisos);

        // segun el piso le muestro las opciones de direccion disponibles
        String direccion;
        if (piso == 1) {
            // en el primer piso solo puede subir
            System.out.println("Solo puedes ir hacia SUBIR desde el piso 1.");
            direccion = "SUBIR";
        } else if (piso == totalPisos) {
            // en el ultimo piso solo puede bajar
            System.out.println("Solo puedes ir hacia BAJAR desde el piso " + totalPisos + ".");
            direccion = "BAJAR";
        } else {
            direccion = leerDireccion();
        }

        sistema.llamarAscensorDesdePiso(piso, direccion);
        sistema.procesarSolicitudes();
    }

    // opcion 2: el usuario ya esta dentro y elige a que piso ir
    static void menuSeleccionarPisoInterior() {
        System.out.println("Estas dentro del ascensor. Ascensor en piso: "
                + sistema.getAscensor().getPisoActual());

        // el usuario puede ingresar varios pisos antes de que el ascensor se mueva
        boolean agregarMas = true;
        while (agregarMas) {
            int destino = leerEntero("A que piso quieres ir? (1 - " + totalPisos + "): ", 1, totalPisos);
            sistema.seleccionarPisoDesdeAscensor(destino);

            System.out.print("Agregar otro piso? (s/n): ");
            String resp = scanner.nextLine().trim().toLowerCase();
            agregarMas = resp.equals("s");
        }

        sistema.procesarSolicitudes();
    }

    // opcion 3: boton de mantener puerta abierta
    static void menuMantenerPuerta() {
        boolean estaActivo = sistema.getAscensor().getPuerta().isMantenerAbierta();

        if (estaActivo) {
            sistema.getAscensor().desactivarMantenerPuertaAbierta();
        } else {
            sistema.mantenerPuertaAbierta();
        }
    }

    // opcion 4: simular que hay un obstaculo en la puerta
    static void menuObstaculo() {
        boolean hayObstaculo = sistema.getAscensor().getPuerta().isHayObstaculo();

        if (hayObstaculo) {
            System.out.println("Habia un obstaculo. Removiendo...");
            sistema.reportarObstaculoEnPuerta(false);
        } else {
            System.out.println("Simulando obstaculo en la puerta del ascensor.");
            sistema.reportarObstaculoEnPuerta(true);
        }
    }

    // lee un numero del usuario y valida que este en el rango correcto
    static int leerEntero(String mensaje, int min, int max) {
        int valor = -1;
        while (valor < min || valor > max) {
            System.out.print(mensaje);
            try {
                valor = Integer.parseInt(scanner.nextLine().trim());
                if (valor < min || valor > max) {
                    System.out.println("  [!] Ingresa un numero entre " + min + " y " + max + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("  [!] Eso no es un numero valido.");
            }
        }
        return valor;
    }

    // le pregunta al usuario si quiere subir o bajar
    static String leerDireccion() {
        String dir = "";
        while (!dir.equals("SUBIR") && !dir.equals("BAJAR")) {
            System.out.print("Direccion (SUBIR / BAJAR): ");
            dir = scanner.nextLine().trim().toUpperCase();
            if (!dir.equals("SUBIR") && !dir.equals("BAJAR")) {
                System.out.println("  [!] Escribe SUBIR o BAJAR.");
            }
        }
        return dir;
    }
}