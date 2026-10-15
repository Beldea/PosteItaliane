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
            // se la lista è vuota il nuovo elemento è sia head che tail
            head = nuovo;
            tail = nuovo;
            return;
        }

        nuovo.setPrev(tail);   // nuovo punta indietro alla vecchia tail
        tail.setNext(nuovo);   // la vecchia tail punta avanti a nuovo
        tail = nuovo;          // nuovo diventa la tail
        
    }

    public T deQueue(int peso) {
        try {
            Thread.currentThread().sleep(peso);
        } catch (InterruptedException ex) {
            System.out.println("Thread interrotto: " + ex.getMessage());
        }
            if (head == null) {
            System.out.println("La lista è vuota");
            return null;
        }

        T value = head.getPeso();
        head = head.getNext();

        if (head == null) {
            // era l'unico elemento
            tail = null;
        } else {
            head.setPrev(null);
        }
        System.out.println("Cliente: " + value + " servito");
        return value;
        

    }
    @Override 
    public String toString() {
        String result = "";
        Nodo<T> current = head;
        while (current != null) {
            result += current.getPeso() + " ";
            current = current.getNext();
        }
        return result;
    };


}
