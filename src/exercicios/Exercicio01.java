package exercicios;

public class Exercicio01 {
    public static void main(String[] args) {
        int dividendo = 10;
        int divisor = 0;

        try {
            int resultado = dividendo / divisor;
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException excecao) {
            System.out.println("Não é possível dividir um número inteiro por zero.");
        }
    }
}
