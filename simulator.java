public class Simulator {
    public static void main(String[] args) {
        Queue<Integer> queue = new Queue<>();

        Biglietteria biglietteriaThread = new Biglietteria(queue);
        Banco bancoThread = new Banco(queue, "Banco 1");
        Banco bancoThread2 = new Banco(queue, "Banco 2");
        System.out.println(bancoThread.getBancoName() + " e " + bancoThread2.getBancoName() + " sono pronti a servire i clienti.");
        biglietteriaThread.start();

        bancoThread.start();
        bancoThread2.start();
    }
}