
public class Queue<T> {

    private Nodo<T> head;
    private Nodo<T> tail;

    public Queue() {
        head = null;
        tail = null;
    }

    public synchronized void enqueue(Nodo<T> nodo) {
        nodo.setNext(null);
        nodo.setPrev(tail);

        if (tail == null) {
            head = nodo;
            tail = nodo;
        } else {
            tail.setNext(nodo);
            tail = nodo;
        }

        System.out.println("Cliente aggiunto: " + nodo.getPeso());
        stampaLista();
    }

    public synchronized T deQueue() {
        if (head == null) {
            return null;
        }

        Nodo<T> nodo = head;
        T valore = nodo.getPeso();

        long attesa = System.currentTimeMillis()- nodo.getTimestamp();

        head = head.getNext();

        if (head == null) {
            tail = null;
        } else {
            head.setPrev(null);
        }

        System.out.println("Cliente rimosso dalla coda: " + valore);

        System.out.println("Tempo di attesa: " + attesa / 1000.0 + " secondi");
        stampaLista();
        return valore;
    }

    public void stampaLista() {
        String lista = "";
        Nodo<T> corrente = head;

        while (corrente != null) {
            lista += corrente.getPeso();

            if (corrente.getNext() != null) {
                lista += " , ";
            }

            corrente = corrente.getNext();
        }

        if (lista.length() == 0) {
            lista += "(nessun cliente in attesa)";
        }

        System.out.println("Lista completa clienti in attesa: " + lista);
    }

    @Override
    public String toString() {
        String risultato = "";
        Nodo<T> corrente = head;

        while (corrente != null) {
            risultato += corrente.getPeso() + ", ";
            if (corrente.getNext() != null) {
                risultato += ", ";
            }

            corrente = corrente.getNext();
        }

        return risultato;
    }
}
