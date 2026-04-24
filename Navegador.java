import java.util.Stack;
import java.util.Scanner;

public class Navegador {
    Stack<PaginaWeb> historial = new Stack<>();

    public void visitarPagina(Scanner sc) {
        System.out.print("Ingrese URL: ");
        String url = sc.nextLine();

        System.out.print("Ingrese título: ");
        String titulo = sc.nextLine();

        historial.push(new PaginaWeb(url, titulo));
        System.out.println("Página agregada.");
    }

    public void retroceder() {
        if (historial.size() > 1) {
            historial.pop();
            System.out.println("Página actual: " + historial.peek());
        } else {
            System.out.println("No hay más páginas.");
        }
    }

    public void mostrarHistorial() {
        if (historial.isEmpty()) {
            System.out.println("Historial vacío.");
            return;
        }

        for (PaginaWeb p : historial) {
            System.out.println(p);
        }
    }
}