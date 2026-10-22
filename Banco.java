public class Banco extends Thread  {

    private Queue<Cliente> biglietteriaQueue;
    private String bancoName;
    private int priorita;

    public Banco(Queue<Cliente> queue, String bancoName) {
        this(queue, bancoName, 0);
    }

    public Banco(Queue<Cliente> queue, String bancoName, int priorita) {
        this.biglietteriaQueue = queue;
        this.bancoName = bancoName;
        this.priorita = priorita;
    }

    public String getBancoName() {
        return bancoName;
    }

    public int getPriorita() {
        return priorita;
    }

    @Override
    public void run() {

        while (!Thread.currentThread().isInterrupted()) {

            Cliente cliente = biglietteriaQueue.deQueue();

            if (cliente == null) {
                try {
                    Thread.sleep(100);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    return;
                }

                continue;
            }

            String tipoBanco;

            if (priorita == 0) {
                tipoBanco = "NORMALE";
            } else {
                tipoBanco = "PRIORITARIO " + priorita;
            }

            System.out.println(bancoName + " (" + tipoBanco + ") serve: "+ cliente.getTipo()+ " | Peso: " + cliente.getPeso());

            int tempoServizio = cliente.getPeso();

            try {
                Thread.sleep(tempoServizio);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
                return;
            }

            System.out.println(bancoName + " ha terminato di servire: "+ cliente.getTipo()+ " | Peso: " + cliente.getPeso());
        }
    }
}   