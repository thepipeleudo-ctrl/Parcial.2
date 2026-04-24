import java.time.LocalDateTime;

public class PaginaWeb {
    String url;
    String titulo;
    LocalDateTime fechaAcceso;

    public PaginaWeb(String url, String titulo) {
        this.url = url;
        this.titulo = titulo;
        this.fechaAcceso = LocalDateTime.now();
    }

    public String toString() {
        return "Titulo: " + titulo + " | URL: " + url + " | Fecha: " + fechaAcceso;
    }
}