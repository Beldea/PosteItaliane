import java.util.Random;

public class Biglietteria extends Thread {
    private Random random = new Random();
    private Queue queue;
    

    public Biglietteria(Queue queue) {
        this.queue = queue;
    }

    public void creaCliente() {
        int tempo;
        int tipo;
        long timestamp = System.currentTimeMillis();

        tipo = random.nextInt(3);
        tempo = random.nextInt(2000) + 1000;

        try {
            Thread.sleep(tempo);
        } catch (InterruptedException ex) {
            System.out.println("Thread interrotto: " + ex.getMessage());
            Thread.currentThread().interrupt();
            return;
        }

        switch (tipo) {
            case 0:
                Pacco pacco = new Pacco(random.nextInt(100) + 50, 
                random.nextInt(25) + 5);
                Nodo nodoPacco = new Nodo(pacco.getPeso());
                nodoPacco.setTimestamp(System.currentTimeMillis());
                queue.enqueue(nodoPacco);
                System.out.println(nodoPacco.getTimestamp());
                System.out.println("Pacco creato: " + pacco.getPeso());
                break;

            case 1:
                Pagamento pagamento = new Pagamento("Mittente", "Destinatario", random.nextInt(1000) + 1);
                Nodo nodoPagamento = new Nodo(pagamento.getPeso());
                queue.enqueue(nodoPagamento);
                nodoPagamento.setTimestamp(System.currentTimeMillis());
                System.out.println(nodoPagamento.getTimestamp());
                System.out.println("Pagamento creato: " + pagamento.getPeso());
                break;

            case 2:
                finanziamento finanziamento = new finanziamento(random.nextInt(49000) + 1000, random.nextInt(8) + 4);
                Nodo nodofinanziamento = new Nodo(finanziamento.getPeso());
                queue.enqueue(nodofinanziamento);
                nodofinanziamento.setTimestamp(System.currentTimeMillis());
                System.out.println(nodofinanziamento.getTimestamp());
                System.out.println("Finanziamento creato: " + finanziamento.getPeso());
                break;
        }
    }

    @Override
    public void run() {
        int j = 1;

        for (int i = 0; i < 100; i++) {
            creaCliente();

            if (i % j + 1 == 0) {
                try {
                    Thread.sleep(10000);
                } catch (InterruptedException ex) {
                    System.out.println("Thread interrotto: " + ex.getMessage());
                    Thread.currentThread().interrupt();
                    return;
                }

                j++;
            }
        }
    }
}