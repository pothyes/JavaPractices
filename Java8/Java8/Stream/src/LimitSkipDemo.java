import java.util.Comparator;
import java.util.List;

public class LimitSkipDemo {
    public static void main(String[] args) {
        List<Integer > l=List.of(10,15,26,21,20,50);

        l.stream()
                .limit(4)
                .forEach(System.out::println);
        System.out.println();

        l.stream()
                .skip(3)
                .forEach(System.out::println);
        System.out.println();

        l.stream()
                .sorted()
                .limit(3)
                .forEach(System.out::println);
        System.out.println();

        l.stream()
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .forEach(System.out::println);
        System.out.println();

        l.stream()
                .filter(n->n%2==0)
                .limit(3)
                .forEach(System.out::println);
        System.out.println();

        l.stream()
                .sorted()
                .skip(2)
                .limit(3)
                .forEach(System.out::println);



    }
}
