
public class Simulator {

    public static void main(String[] args) {
        Queue<Cliente> queue = new Queue<>();

        Biglietteria biglietteria = new Biglietteria(queue);

        Banco banco1 = new Banco(queue, "Banco 1");

        Banco banco5 = new Banco(queue, "Banco 2", 3);

        banco1.start();
        banco5.start();

        biglietteria.start();
    }
}
