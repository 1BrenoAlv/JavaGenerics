package exercicios;

import java.util.HashMap;

public class Exercicio06 {
    public static void main(String[] args) {
        HashMap<String, Integer> estoque = new HashMap<>();
        estoque.put("Arroz", 10);
        estoque.put("Feijão", 8);
        estoque.put("Macarrão", 15);

        String produto = "Feijão";
        System.out.println("Quantidade de " + produto + ": " + estoque.get(produto));
    }
}
