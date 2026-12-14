import java.io.FilterOutputStream;
import java.util.ArrayList;
import java.util.List;

public class Counter {
    public static void main(String[] args) {
        List<Integer> l=List.of(10,29,10,26,27);

        long result=l.stream()
                .count();
        System.out.println(result);
        System.out.println("----------------");

        long result1=l.stream()
                .filter(n->n%2==0)
                .count();
        System.out.println(result1);

        System.out.println("-------------");

        long result3=l.stream()
                .filter(n->n>25)
                .count();
        System.out.println(result3);

        System.out.println("-----------------");

        long result4=l.stream()
                .distinct()
                .count();
        System.out.println(result4);
        System.out.println("-------------------");

        long result5=l.stream()
                .distinct()
                .filter(n->n%2==0)
                .count();
        System.out.println(result5);
        System.out.println("-----------------");

        long result6=l.stream()
                .filter(n->20<n)
                .distinct()
                        .count();
        System.out.println(result6);

        System.out.println("-----------------");
        long result7=l.stream()
                .filter(n->n%2==0 && n>20)
                .distinct()
                .count();
        System.out.println(result7);
    }
}
