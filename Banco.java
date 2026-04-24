import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Banco {
    Queue<Cliente> cola = new LinkedList<>();
    Queue<Cliente> atendidos = new LinkedList<>();
    int contador = 1;

    public void llegarCliente(Scanner sc) {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Servicio: ");
        String servicio = sc.nextLine();

        Cliente c = new Cliente(contador++, nombre, servicio);
        cola.add(c);
        System.out.println("Cliente agregado.");
    }

    public void atenderCliente() {
        if (!cola.isEmpty()) {
            Cliente c = cola.poll();
            c.atendido = true;
            atendidos.add(c);
            System.out.println("Atendido: " + c.nombre);
        } else {
            System.out.println("No hay clientes.");
        }
    }

    public void siguienteCliente() {
        if (!cola.isEmpty()) {
            System.out.println("Siguiente: " + cola.peek());
        } else {
            System.out.println("Cola vacía.");
        }
    }

    public void mostrarCola() {
        if (cola.isEmpty()) {
            System.out.println("Cola vacía.");
            return;
        }

        for (Cliente c : cola) {
            System.out.println(c);
        }
    }

    public void mostrarTurnos() {
        System.out.println("Atendidos:");
        for (Cliente c : atendidos) {
            System.out.println(c);
        }

        System.out.println("Pendientes:");
        for (Cliente c : cola) {
            System.out.println(c);
        }
    }
}