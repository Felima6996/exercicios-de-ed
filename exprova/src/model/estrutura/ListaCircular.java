package model.estrutura;

public class ListaCircular {
    private NoCircular atual = null;

    public void adicionar(String type, String dado) {
        if (atual == null) {
            atual = new NoCircular(type);
            atual.getFilaInterna().enqueue(dado);
            return;
        }

        NoCircular aux = atual;
        boolean encontrado = false;
        do {
            if (aux.getType().equals(type)) {
                aux.getFilaInterna().enqueue(dado);
                encontrado = true;
                break;
            }
            aux = aux.getProximo();
        } while (aux != atual);

        if (!encontrado) {
            NoCircular novo = new NoCircular(type);
            novo.getFilaInterna().enqueue(dado);
            
            NoCircular atras = atual.getAnterior();
            
            novo.setProximo(atual);
            novo.setAnterior(atras);
            atras.setProximo(novo);
            atual.setAnterior(novo);
        }
    }

    public String removerEquilibrado() {
        if (atual == null) return "Vazio";

        NoCircular inicial = atual;
        while (atual.getFilaInterna().toString().equals("[]")) {
            atual = atual.getProximo();
            if (atual == inicial) return "Todas as filas vazias";
        }

        String dado = atual.getFilaInterna().dequeue();
        String log = "[" + atual.getType() + "]: " + dado;

        atual = atual.getProximo();
        return log;
    }
}