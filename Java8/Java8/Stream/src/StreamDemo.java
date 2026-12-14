import java.util.ArrayList;
import java.util.List;

public class StreamDemo {
    public static void main(String[] args) {
        List<Integer> l=new ArrayList<>();
        l.add(20);
        l.add(50);
        l.add(78);
        l.add(87);
        l.add(67);

        l.stream()
                .filter(n->n>20)
                .forEach(System.out::println);

        System.out.println("--------------");
        l.stream()
                .filter((n)->n%2==0)
                .forEach((n)->System.out.println(n));

        System.out.println("--------------");
        l.stream()
                .filter((n)->n%2!=0)
                .forEach((n)->System.out.println(n));

        System.out.println("-------------------");
        l.stream()
                .filter((n)->n>50 && n%2==0)
                .forEach(System.out::println);
    }
}
