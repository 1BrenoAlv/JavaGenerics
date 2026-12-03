package exercicios;

import java.util.ArrayList;

public class Exercicio03 {
    public static void main(String[] args) {
        ArrayList<String> nomes = new ArrayList<>();
        nomes.add("Ana");
        nomes.add("Bruno");
        nomes.add("Carla");

        System.out.println("Tamanho da lista: " + nomes.size());
        System.out.println("Nome no índice 1: " + nomes.get(1));
    }
}
