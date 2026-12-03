package exercicios;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Exercicio08 {
    public static void main(String[] args) {
        List<Integer> numeros = new ArrayList<>();
        numeros.add(10);
        numeros.add(20);
        numeros.add(30);

        Iterator<Integer> iterador = numeros.iterator();
        while (iterador.hasNext()) {
            int numero = iterador.next();
            System.out.println(numero);
        }
    }
}
