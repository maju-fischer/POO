package org.example;

public class Pix implements MeioPagamento{

    @Override
    public void pagar(double valor) {
        System.out.println("Pagando" + valor + "com  ");

    }

    @Override
    public String tipo() {
        return "Pix";
    }
}
