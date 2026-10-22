
public class finanziamento {

    private int importo;
    private int durata;
    private int peso;

    public finanziamento(int importo, int durata) {
        this.importo = importo;
        this.durata = durata;
        aggiornaPeso();
    }

    public int getImporto() {
        return importo;
    }

    public void setImporto(int importo) {
        this.importo = importo;
        aggiornaPeso();
    }

    public int getDurata() {
        return durata;
    }

    public void setDurata(int durata) {
        this.durata = durata;
        aggiornaPeso();
    }

    private void aggiornaPeso() {
        if (durata != 0) {
            peso = importo / durata;
        }
    }

    public int getPeso() {
        return peso;
    }
}
