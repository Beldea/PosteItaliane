
public class Simulator {

    public static void main(String[] args) {
        Queue<Cliente> queue = new Queue<>();

        Biglietteria biglietteria = new Biglietteria(queue);

        Banco banco1 = new Banco(queue, "Banco 1");
        Banco banco2 = new Banco(queue, "Banco 2");

        Banco banco3 = new Banco(queue, "Banco 3", 1);
        Banco banco4 = new Banco(queue, "Banco 4", 2);
        Banco banco5 = new Banco(queue, "Banco 5", 3);

        banco1.start();
        banco2.start();
        banco3.start();
        banco4.start();
        banco5.start();

        biglietteria.start();
    }
}
