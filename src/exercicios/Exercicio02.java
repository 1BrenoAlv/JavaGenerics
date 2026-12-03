package exercicios;

public class Exercicio02 {
    public static void main(String[] args) {
        String[] textos = {"123", "abc"};

        for (String texto : textos) {
            try {
                int numero = Integer.parseInt(texto);
                System.out.println("Número convertido: " + numero);
            } catch (NumberFormatException excecao) {
                System.out.println("Não foi possível converter: " + texto);
            }
        }
    }
}
