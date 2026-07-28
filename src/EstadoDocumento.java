public class EstadoDocumento {
    private String contenido;

    public EstadoDocumento(String contenido) {
        this.contenido = contenido;
    }

    public String getContenido() {
        return contenido;
    }

    @Override
    public String toString() {
        return contenido;
    }
}