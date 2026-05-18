package org.example;

public class Pix implements MeioPagamento{

    @Override
    public void pagar(double valor) {
        System.out.println("Pagando " + valor + " com  " + tipo());

    }

    @Override
    public String tipo() {
        return "Pix";
    }
}
