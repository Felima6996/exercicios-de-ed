package view;

import controller.FilaFifoController;

public class FilaFifo {
    public static void main(String[] args) {
        try {
            FilaFifoController control = new FilaFifoController();
            System.out.println(control.testeBalanceamento());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}