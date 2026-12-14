import java.util.Comparator;
import java.util.List;

public class SorterDemo {
    public static void main(String[] args) {
        List<Integer> l=List.of(10,17,21,1,2,5,19,67,75);

        System.out.println("--------asending Order--------");
        l.stream()
                .sorted()
                .forEach(System.out::println);

        System.out.println("----------Desending Order--------");
        l.stream()
                .sorted(Comparator.reverseOrder())
                .forEach(n-> System.out.print(n));

        System.out.println("----------------------");
        l.stream()
                .filter(n->n%2==0)
                .sorted()
                .forEach(System.out::println);

        System.out.println("----------------------");

        l.stream()
                .filter(n->30<n)
                .sorted(Comparator.reverseOrder())
                .forEach(System.out::println);

        System.out.println("----------------------");

        l.stream()
                .map(n->n*n)
                .sorted()
                .forEach(System.out::println);
    }
}


class DistinctDemo{
    public static void main(String[] args) {
        List<Integer> l=List.of(10,29,87,21,28,1,90,34,10,17,87);

        l.stream()
                .distinct()
                .forEach(n-> System.out.print(n +" "));
        System.out.println();

        System.out.println("-------------");
        l.stream()
                .distinct()
                .sorted()
                .forEach(n-> System.out.print(n+"  "));
        System.out.println();

        System.out.println("---------------");
        l.stream()
                .filter(n->n%2==0)
                .distinct()
                .sorted()
                .forEach(System.out::println);

        System.out.println("--------------");

        l.stream()
                .map(n->n*n)
                .sorted()
                .forEach(System.out::println);

        System.out.println("-----------------");

        l.stream()
                .filter(n->20<n)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .forEach(System.out::println);



    }
}
