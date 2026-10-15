
public class Simulator {
    public static void main(String[] args) {
        Queue queue = new Queue();


        Biglietteria biglietteriaThread = new Biglietteria(queue);
        Banco bancoThread = new Banco(queue);

        biglietteriaThread.start();
        bancoThread.start();
    }
}