package exercicios;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class SetimoDesafio {
    /*
    Com a ajuda da Stream API, encontre o segundo número maior da lista e exiba o resultado no
    console.
     */

    public static void main(String[] args) {
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);

        numeros.stream().max(Integer::compareTo).ifPresent(System.out::println);

    }
}
