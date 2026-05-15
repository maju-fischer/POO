package org.example;


import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {

        List<MeioPagamento> pagamentos = new ArrayList<>();
        pagamentos.add(new CartaoCredito());
        pagamentos.add(new Pix());
        pagamentos.add(new Boleto());

        for (MeioPagamento pagamento : pagamentos){
            pagamento.pagar(100.00);
        }
    }
}
