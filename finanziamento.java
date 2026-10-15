public class finanziamento {
    private int importo;
    private int durata;
    private int peso;

    public finanziamento(int importo, int durata) {
        this.importo = importo;
        this.durata = durata;
        this.peso = importo / durata;
    }

    public int getImporto() {
        return importo;
    }

    public void setImporto(int importo) {
        this.importo = importo;
    }

    public int getDurata() {
        return durata;
    }

    public void setDurata(int durata) {
        this.durata = durata;
    }

    public int setPeso() {
        this.peso = this.importo / this.durata;
        return peso;
    }

    public int getPeso() {
        setPeso();
        return peso;
    }



    

}
