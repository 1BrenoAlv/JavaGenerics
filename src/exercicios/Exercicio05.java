package exercicios;

import java.util.HashSet;

public class Exercicio05 {
    public static void main(String[] args) {
        HashSet<String> nomes = new HashSet<>();
        nomes.add("Ana");
        System.out.println("Tamanho após a primeira inclusão: " + nomes.size());

        nomes.add("Ana");
        System.out.println("Tamanho após a inclusão duplicada: " + nomes.size());
    }
}
