import java.time.LocalDateTime;

public class Cliente {
    int id;
    String nombre;
    String tipoServicio;
    LocalDateTime horaLlegada;
    boolean atendido;

    public Cliente(int id, String nombre, String tipoServicio) {
        this.id = id;
        this.nombre = nombre;
        this.tipoServicio = tipoServicio;
        this.horaLlegada = LocalDateTime.now();
        this.atendido = false;
    }

    public String toString() {
        return "Turno: " + id + " | Nombre: " + nombre +
               " | Servicio: " + tipoServicio +
               " | Atendido: " + atendido;
    }
}