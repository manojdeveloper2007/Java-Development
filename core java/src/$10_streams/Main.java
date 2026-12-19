package $10_streams;

import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(
                10, 25, 30, 45, 50, 60, 75, 80, 90, 100
        );

        List<Integer> even = numbers.stream()
                .filter(n -> n % 2 == 0)
                .toList();

        List<Integer> odd = numbers.stream()
                .filter(n -> n % 2 != 0)
                .toList();

        List<Integer> desc = numbers.stream()
                .sorted(Comparator.reverseOrder())
                .toList();

        System.out.println(even);
        System.out.println(odd);

        desc.stream().forEach(num -> System.out.print(num + " "));
        System.out.println();
        int sum = numbers.stream().reduce(0 , (a,b) -> a+b);
        System.out.println("Sum : "+sum);

        List<Integer> square = numbers.stream()
                .map(num -> num * num)
                .toList();

        System.out.println(square);
    }
}
