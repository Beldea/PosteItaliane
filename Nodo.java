public class Nodo<T> {
    private T peso;
    private Nodo<T> next;
    private Nodo<T> prev;
    private long timestamp;

    public Nodo(T peso) {
        this.peso = peso;
        this.next = null;
        this.prev = null;
        this.timestamp = System.currentTimeMillis();
    }

    public T getPeso() {
        return peso;
    }

    public void setPeso(T peso) {
        this.peso = peso;
    }

    public Nodo<T> getNext() {
        return next;
    }

    public void setNext(Nodo<T> next) {
        this.next = next;
    }

    public void setPrev(Nodo<T> prev) {
        this.prev = prev;
    }

    public Nodo<T> getPrev() {
        return prev;
    }
    
    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp() {
        this.timestamp = System.currentTimeMillis();
    }

}
