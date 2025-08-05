package exercicios;

import java.util.Arrays;
import java.util.List;

public class DecimoDesafio {
    /*
    Utilize a Stream API para agrupar os valores ímpares múltiplos de 3 ou de 5 e exiba o
    resultado no console.
     */

    public static void main(String[] args) {
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);
        numeros.stream().filter(a -> a % 3 == 0 || a % 5 == 0).forEach(System.out::println);
    }
}
