public class NodoDoble {
    private EstadoDocumento estado;
    private NodoDoble anterior;
    private NodoDoble siguiente;

    public NodoDoble(EstadoDocumento estado) {
        this.estado = estado;
        this.anterior = null;
        this.siguiente = null;
    }

    public EstadoDocumento getEstado() {
        return estado;
    }

    public NodoDoble getAnterior() {
        return anterior;
    }

    public void setAnterior(NodoDoble anterior) {
        this.anterior = anterior;
    }

    public NodoDoble getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoDoble siguiente) {
        this.siguiente = siguiente;
    }
}