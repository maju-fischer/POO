package org.example;

public class CartaoCredito implements MeioPagamento{


    @Override
    public void pagar(double valor) {;
        System.out.println("Pagando R$ " + valor + " com ");
    }

    @Override
    public String tipo() {
        return "Cartão de Credito" ;
    }

}