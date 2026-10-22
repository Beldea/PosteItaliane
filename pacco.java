
public class Pacco {

    private String nomePacco;
    private String mittente;
    private String destinatario;
    private int distanza;
    private int pesoPacco;
    private int peso;

    public Pacco(int distanza, int pesoPacco) {
        this.distanza = distanza;
        this.pesoPacco = pesoPacco;
        this.peso = pesoPacco * distanza;
    }

    public String getNomePacco() {
        return nomePacco;
    }

    public void setNomePacco(String nomePacco) {
        this.nomePacco = nomePacco;
    }

    public String getMittente() {
        return mittente;
    }

    public void setMittente(String mittente) {
        this.mittente = mittente;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    public void setDistanza(int distanza) {
        this.distanza = distanza;
        aggiornaPeso();
    }

    public int getDistanza() {
        return distanza;
    }

    public int getPesoPacco() {
        return pesoPacco;
    }

    public void setPesoPacco(int pesoPacco) {
        this.pesoPacco = pesoPacco;
        aggiornaPeso();
    }

    private void aggiornaPeso() {
        this.peso = pesoPacco * distanza;
    }

    public int getPeso() {
        return peso;
    }
}
