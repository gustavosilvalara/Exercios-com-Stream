package exercicios;

import java.util.Arrays;
import java.util.List;

public class QuintoDesafio {
    /*
    Com a Stream API, calcule a média dos números maiores que 5 e exiba o resultado no console.
     */

    public static void main(String[] args) {
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);

        List<Integer> maiorQueCinco = numeros.stream().filter(a -> a > 5).toList();
        int soma = maiorQueCinco.stream().reduce(0, Integer::sum);
        int resultado = soma / maiorQueCinco.size();
        System.out.println(resultado);

        System.out.println( numeros.stream().filter(a -> a > 5).mapToInt(Integer::intValue).average());
    }
}
