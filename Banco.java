public class Banco extends Thread {
    private Queue biglietteriaQueue;
    private String bancoName;
    public Banco(Queue queue, String bancoName) {
        this.biglietteriaQueue = queue;
        this.bancoName = bancoName;
    }


    public String getBancoName() {
        return bancoName;
    }

    @Override
    public void run() {
        while (true) {
            Object cliente = biglietteriaQueue.deQueue();
            if(cliente != null) {
                System.out.println(bancoName + " ha servito un cliente con peso: " + cliente);
            } else {
                try {
                    Thread.sleep(100);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            if (cliente == null) {
                try {
                    Thread.sleep(100);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }
}