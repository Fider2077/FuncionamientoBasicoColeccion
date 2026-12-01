public class EstructuraConexion {
    private JugadaAjedrez dato; // La carga útil es tu objeto JugadaAjedrez
    private EstructuraConexion next;   // La referencia al próximo eslabón de la cadena
    private EstructuraConexion prev;

    public EstructuraConexion(JugadaAjedrez dato) {
        this.dato = dato;
        this.next = null;
        this.prev = null;
    }

    public JugadaAjedrez getDato() {
        return dato;
    }

    public void setDato(JugadaAjedrez dato) {
        this.dato = dato;
    }

    public EstructuraConexion getSiguiente() {
        return next;
    }

    public void setSiguiente(EstructuraConexion siguiente) {
        this.next = siguiente;
    }

    public EstructuraConexion getPrev(){
        return this.prev;
    }

    public void setPrev(EstructuraConexion prev){
        this.prev = prev;
    }

    //Metodos de la clase
    public void definirConexiones(EstructuraConexion jugada){
        this.next = jugada;
        if (jugada != null){
            jugada.setPrev(this);
        }
    }
}
