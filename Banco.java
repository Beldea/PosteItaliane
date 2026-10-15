public class Banco extends Thread {
    private Biglietteria biglietteriaThread;

    public Banco(Biglietteria biglietteriaThread, Queue queue) {
        this.biglietteriaThread = biglietteriaThread;
        queue.deQueue(queue.getPeso());
    }

    @Override
    public void run() {
        try {
            biglietteriaThread.join();
        } catch (InterruptedException e) {
            System.out.println("Thread interrotto: " + e.getMessage());
        }
        System.out.println("Banco chiuso.");
    }
    
}
