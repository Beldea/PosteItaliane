public class Simulator {
        public static void main(String[] args) {

        Queue queue = new Queue();
        Biglietteria biglietteriaThread = new Biglietteria(queue);
        biglietteriaThread.start();
        biglietteriaThread.run();
        Banco bancoThread = new Banco(biglietteriaThread, queue);
        bancoThread.start();
        bancoThread.run();
        }
}
