public class printer extends Thread {
    public void Printer(Queue queue) {
            for(int i = 0; i < 100; i++){
                try {
                Thread.currentThread().sleep(5000);
            } catch (InterruptedException ex) {
                System.out.println("Thread interrotto: " + ex.getMessage());
            }
            System.out.println(queue.toString());
        }
    }
}
