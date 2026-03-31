import java.time.LocalDateTime;

public class Post {
    private String url;
    private LocalDateTime fecha;

    public Post(String url) {
        this.url = url;
        fecha=LocalDateTime.now();

    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }
}
