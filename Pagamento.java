
public class Pagamento {

    private String mittente;
    private String destinatario;
    private int importo;
    private int peso;

    public Pagamento(String mittente, String destinatario, int importo) {
        this.mittente = mittente;
        this.destinatario = destinatario;
        this.importo = importo;
        this.peso = importo * 3;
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

    public int getImporto() {
        return importo;
    }

    public void setImporto(int importo) {
        this.importo = importo;
        this.peso = importo * 3;
    }

    public int getPeso() {
        return peso;
    }
}
