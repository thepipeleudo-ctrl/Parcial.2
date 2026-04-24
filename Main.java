import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Navegador nav = new Navegador();
        Banco banco = new Banco();

        int opcion;

        do {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Navegador (Pila)");
            System.out.println("2. Banco (Cola)");
            System.out.println("0. Salir");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    menuNavegador(sc, nav);
                    break;
                case 2:
                    menuBanco(sc, banco);
                    break;
            }

        } while (opcion != 0);
    }

    public static void menuNavegador(Scanner sc, Navegador nav) {
        int op;
        do {
            System.out.println("\n--- NAVEGADOR ---");
            System.out.println("1. Visitar página");
            System.out.println("2. Retroceder");
            System.out.println("3. Ver historial");
            System.out.println("0. Volver");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1:
                    nav.visitarPagina(sc);
                    break;
                case 2:
                    nav.retroceder();
                    break;
                case 3:
                    nav.mostrarHistorial();
                    break;
            }
        } while (op != 0);
    }

    public static void menuBanco(Scanner sc, Banco banco) {
        int op;
        do {
            System.out.println("\n--- BANCO ---");
            System.out.println("1. Llegar cliente");
            System.out.println("2. Atender cliente");
            System.out.println("3. Ver siguiente");
            System.out.println("4. Ver cola");
            System.out.println("5. Ver turnos");
            System.out.println("0. Volver");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1:
                    banco.llegarCliente(sc);
                    break;
                case 2:
                    banco.atenderCliente();
                    break;
                case 3:
                    banco.siguienteCliente();
                    break;
                case 4:
                    banco.mostrarCola();
                    break;
                case 5:
                    banco.mostrarTurnos();
                    break;
            }
        } while (op != 0);
    }
}
