package modelos;

public class AmigoSimplificado {

    private String apodo;
    private String fecha_amistad;

    public AmigoSimplificado(String apodo, String fech_amistad) {
        this.apodo = apodo;
        this.fecha_amistad = fech_amistad;
    }

    public String getApodo() {
        return this.apodo;
    }

    public String getFechaAmistad() {
        return this.fecha_amistad;
    }
}
