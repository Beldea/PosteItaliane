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
    
    public void enqueue(Nodo<T> Nodo) {
        Nodo<T> nuovo = new Nodo<T>(Nodo.getPeso());

        if (tail == null) {
            head = nuovo;
            tail = nuovo;
        } else {
            nuovo.setPrev(tail);
            tail.setNext(nuovo);
            tail = nuovo;
        }
    }

    public T deQueue() {

    if (head == null) {
        return null;
    }

    T value = head.getPeso();
    int peso = (Integer) value;

    head = head.getNext();

    if (head == null) {
        tail = null;
    } else {
        head.setPrev(null);
    }

    try {
        Thread.sleep(peso);
    } catch (InterruptedException ex) {
        Thread.currentThread().interrupt();
        return null;
    }

    System.out.println("Cliente: " + value + " servito");
    System.out.println("Clienti rimasti in coda: " + this.toString());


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
