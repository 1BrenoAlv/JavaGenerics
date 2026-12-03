package exercicios;

import java.util.ArrayList;
import java.util.List;

public class Exercicio04 {
    public static void main(String[] args) {
        List<String> nomes = new ArrayList<>();
        nomes.add("Ana");
        nomes.add("Bruno");
        nomes.add("Ana");

        System.out.println("Nomes na lista: " + nomes);
        System.out.println("Tamanho da lista: " + nomes.size());
    }
}
