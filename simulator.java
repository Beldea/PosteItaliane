public class simulator {
        public static void main(String[] args) {

        biglietteria biglietteriaThread = new biglietteria();
        biglietteriaThread.start();
        biglietteriaThread.run();
        }
}
