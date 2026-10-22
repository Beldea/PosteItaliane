public class Cliente {

    private String tipo;
    private int peso;

    public Cliente(String tipo, int peso) {
        this.tipo = tipo;
        this.peso = peso;
    }

    public String getTipo() {
        return tipo;
    }

    public int getPeso() {
        return peso;
    }

    @Override
    public String toString() {
        return tipo + " (peso: " + peso + ")";
    }
}