public class HistorialDocumento {
    private NodoDoble cabeza;
    private NodoDoble cola;
    private NodoDoble actual;

    public HistorialDocumento(String contenidoInicial) {
        EstadoDocumento inicial = new EstadoDocumento(contenidoInicial);
        NodoDoble nodoInicial = new NodoDoble(inicial);
        this.cabeza = nodoInicial;
        this.cola = nodoInicial;
        this.actual = nodoInicial;
    }

    public void agregarEstado(String nuevoContenido) {
        EstadoDocumento estado = new EstadoDocumento(nuevoContenido);
        NodoDoble nuevoNodo = new NodoDoble(estado);

        if (actual.getSiguiente() != null) {
            actual.setSiguiente(null);
        }

        nuevoNodo.setAnterior(actual);
        actual.setSiguiente(nuevoNodo);
        actual = nuevoNodo;
        cola = nuevoNodo;
    }

    public String deshacer() {
        if (actual.getAnterior() != null) {
            actual = actual.getAnterior();
            return actual.getEstado().getContenido();
        }
        System.out.println("⚠️ Ya estas en el estado mas antiguo (no se puede deshacer mas).");
        return actual.getEstado().getContenido();
    }

    public String rehacer() {
        if (actual.getSiguiente() != null) {
            actual = actual.getSiguiente();
            return actual.getEstado().getContenido();
        }
        System.out.println("⚠️ Ya estas en el estado mas reciente (no se puede rehacer mas).");
        return actual.getEstado().getContenido();
    }

    public String getContenidoActual() {
        return actual.getEstado().getContenido();
    }
}