package controller;

import model.estrutura.ListaCircular;

public class FilaFifoController {
    public String testeBalanceamento() {
        ListaCircular lista = new ListaCircular();
        StringBuilder sb = new StringBuilder();

        lista.adicionar("http", "Req 1");
        lista.adicionar("http", "Req 2");
        lista.adicionar("pop",  "Mail 1");
        lista.adicionar("smtp", "Send 1");
        lista.adicionar("icmp", "Ping 1");

        sb.append("Processando saídas:\n");
        for (int i = 0; i < 5; i++) {
            sb.append(lista.removerEquilibrado()).append("\n");
        }
        
        return sb.toString();
    }
}
