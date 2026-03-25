package model.estrutura;

public class FilaFifo<T> {
    private No<T> inicio = null;

    public void enqueue(T elemento) {
        No<T> buffer = new No<>(elemento);
        if (this.inicio == null) {
            this.inicio = buffer;
        } else {
            this.last().setProximo(buffer);
        }
    }

    public T dequeue() {
        if (this.inicio == null) {
            return null;
        }
        No<T> primeiro = this.inicio;
        this.inicio = primeiro.getProximo();
        return primeiro.getValor();
    }

    public No<T> last() {
        if (this.inicio == null) {
            return null;
        }
        No<T> buffer = this.inicio;
        while (buffer.getProximo() != null) {
            buffer = buffer.getProximo();
        }
        return buffer;
    }

    @Override
    public String toString() {
        if (this.inicio == null) {
            return "[]";
        }
        StringBuilder builder = new StringBuilder("[");
        No<T> buffer = this.inicio;
        while (buffer != null) {
            builder.append(buffer.getValor());
            if (buffer.getProximo() != null) {
                builder.append(", ");
            }
            buffer = buffer.getProximo();
        }
        builder.append("]");
        return builder.toString();
    }
}