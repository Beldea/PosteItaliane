
import java.util.Random;

public class Biglietteria extends Thread {

    private Random random = new Random();
    private Queue<Cliente> queue;

    public  Biglietteria(Queue<Cliente> queue) {
        this.queue = queue;
    }

    public  void creaCliente() {
        int tipo = random.nextInt(3);
        Cliente cliente;

        switch (tipo) {
            case 0:
                Pacco pacco = new Pacco(random.nextInt(100) + 50,random.nextInt(25) + 5);
                cliente = new Cliente("Pacco", pacco.getPeso());
                break;

            case 1:
                Pagamento pagamento = new Pagamento("Mittente","Destinatario",random.nextInt(1000) + 1);
                cliente = new Cliente("Pagamento", pagamento.getPeso());
                break;

            default:
                Finanziamento finanziamento = new Finanziamento(random.nextInt(49000) + 1000,random.nextInt(8) + 4);
                cliente = new Cliente("Finanziamento",finanziamento.getPeso());
                break;
        }

        Nodo<Cliente> nodo = new Nodo<>(cliente);
        nodo.setTimestamp();
        System.out.println("Creato cliente: " + cliente.getTipo()+ ", peso: " + cliente.getPeso());
        queue.enqueue(nodo);
    }

    @Override
    public void run() {
        for (int i = 0; i < 100; i++) {
            if (Thread.currentThread().isInterrupted()) {
                return;
            }

            try {
                Thread.sleep(random.nextInt(2000) + 1000);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
                return;
            }

            creaCliente();
        }
    }
}
