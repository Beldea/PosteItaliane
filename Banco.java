public class Banco extends Thread {
    private Queue biglietteriaQueue;

    public Banco(Queue queue) {
        this.biglietteriaQueue = queue;
    }

    @Override
    public void run() {
        while (true) {
            Object cliente = biglietteriaQueue.deQueue();
            long timestamp = System.currentTimeMillis();
            System.out.println("Cliente servito in: " + Nodo.getTimestamp());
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