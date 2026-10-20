public class Queue<T> {
    
    private Nodo<T> head;
    private Nodo<T> tail;
    private int peso;

    public Queue() {
        head = null;
        tail = null;
        peso = 0;
    }
    public Nodo<T> getHead() {
        return head;
    }

    public void setHead(Nodo<T> head) {
        this.head = head;
    }

    public Nodo<T> getTail() {
        return tail;
    }

    public void setTail(Nodo<T> tail) {
        this.tail = tail;
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }
    
public void enqueue(Nodo<T> nodo) {
    if (tail == null) {
        head = nodo;
        tail = nodo;
    } else {
        nodo.setPrev(tail);
        tail.setNext(nodo);
        tail = nodo;
    }
}

    public T deQueue() {
    if (head == null) {
        return null;
    }

    Nodo<T> nodo = head;
    T value = nodo.getPeso();

    long tempoDiAttesa =
        System.currentTimeMillis() - nodo.getTimestamp();
    System.out.println("Cliente " + nodo.getPeso() + " servito");
    System.out.println("Tempo di attesa: " + tempoDiAttesa / 1000.0 + " secondi");

    head = head.getNext();


    if (head == null) {
        tail = null;
    } else {
        head.setPrev(null);
    }

    try {
        Thread.sleep((Integer) value);
    } catch (InterruptedException ex) {
        Thread.currentThread().interrupt();
        return null;
    }
    return value;
}
    @Override 
    public String toString() {
        String result = "";
        Nodo<T> current = head;
        while (current != null) {
            result += current.getPeso() + ", ";
            current = current.getNext();
        }
        return result;
    };


}
