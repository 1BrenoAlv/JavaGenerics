package exercicios;

import java.util.LinkedList;
import java.util.Queue;

public class Exercicio07 {
    public static void main(String[] args) {
        Queue<String> chamados = new LinkedList<>();
        chamados.add("Problema no computador");
        chamados.add("Troca de senha");
        chamados.add("Falha na impressora");

        String chamadoAtendido = chamados.poll();
        System.out.println("Chamado removido: " + chamadoAtendido);
        System.out.println("Chamados restantes: " + chamados);
    }
}
