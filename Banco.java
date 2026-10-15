public class Banco extends Thread {
    private Queue biglietteriaQueue;

    public Banco(Queue queue) {
        this.biglietteriaQueue = queue;
    }

    @Override
    public void run() {
        while (true) {
            Object cliente = biglietteriaQueue.deQueue();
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