package model.estrutura;

public class NoCircular {
    private String type;
    private FilaFifo<String> filaInterna;
    private NoCircular proximo;
    private NoCircular anterior;

    public NoCircular(String type) {
        this.type = type;
        this.filaInterna = new FilaFifo<>();
        this.proximo = this; 
        this.anterior = this;
    }

    public String getType() { return type; }
    public FilaFifo<String> getFilaInterna() { return filaInterna; }
    public NoCircular getProximo() { return proximo; }
    public void setProximo(NoCircular proximo) { this.proximo = proximo; }
    public NoCircular getAnterior() { return anterior; }
    public void setAnterior(NoCircular anterior) { this.anterior = anterior; }
}
