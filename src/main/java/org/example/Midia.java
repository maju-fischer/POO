package org.example;

abstract public class Midia {

    private String titulo;
    private int duracaoEmMinutos;

    public Midia (String titulo, int duracaoEmMinutos){
        this.titulo = titulo;
        this.duracaoEmMinutos = duracaoEmMinutos;
    }

    public void exibirDetalhes(){
        System.out.println("Titulo: " + titulo);
        System.out.println("Duração em minutos: " + duracaoEmMinutos + " minutos");
    }

    public abstract double calcularCusto();

    public String getTitulo() {
        return titulo;
    }

    public int getDuracaoEmMinutos() {
        return duracaoEmMinutos;
    }
}

