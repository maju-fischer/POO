package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void processarPlayer (Reproduzivel item){
        item.darPlay();
    }


    public static void main(String[] args){

        Filme filme = new Filme("Duna", 155, "4K");
        Musica musica = new Musica("Bohemian Rhapsody", 6, "Quem");

        System.out.println("===FILME===");
        filme.exibirDetalhes();
        System.out.println("Duração formatada: "
        + ConversorTempo.formatarMinutos(filme.getDuracaoEmMinutos()));
        System.out.printf("Custo: R$ %.2f%n", filme.calcularCusto());

        System.out.println();

        System.out.println("===Musica===");
        musica.exibirDetalhes();
        System.out.println("Duracão formatada: "
        + ConversorTempo.formatarMinutos(musica.getDuracaoEmMinutos()));
        System.out.printf("Custo: R$ %.2f%n" , musica.calcularCusto());

        System.out.println();

        System.out.println("===PLAYER (polimorfismo) ===");
        processarPlayer(filme);
        processarPlayer(musica);

        System.out.println();
        filme.realizarDownload();
    }

}
