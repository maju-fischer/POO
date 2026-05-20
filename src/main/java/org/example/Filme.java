package org.example;

public class Filme extends Midia implements Baixavel,Reproduzivel{


   private String qualidade;

   public Filme(String titulo, int duracaoEmMinutos, String qualidade){
       super(titulo, duracaoEmMinutos);
       this.qualidade = qualidade;
   }

    @Override
    public double calcularCusto() {
       double custo = 10.00;
       if (qualidade.equals("4K")){
           custo += 5.00;
       }
        return custo;
    }

    @Override
    public void darPlay() {
        System.out.println("Reproduzindo filme: " + getTitulo()
                +"[" + qualidade +"] ");
    }

    @Override
    public void realizarDownload() {
        System.out.println("Baixando filme: " + getTitulo()
        + " em " + qualidade);

    }

}
