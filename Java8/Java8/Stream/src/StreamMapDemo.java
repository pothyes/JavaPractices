import java.util.List;

public class StreamMapDemo {
    public static void main(String[] args) {
        List<Integer> l=List.of(12,29,28,23,25);

        l.stream()
                .map(n->n*n)
                .forEach(n-> System.out.println(n));
        System.out.println("-------------");
        l.stream()
                .map(n->n+10)
                .forEach(System.out::println);
        System.out.println("-------------");
        l.stream()
                .map(n->n*n)
                .forEach(System.out::println);

        List<String> ls=List.of("Raja","Kannan","AmalRaj","Abishake");

        ls.stream()
                .map(n->n.toUpperCase())
                .forEach(System.out::println);
        ls.stream()
                .map(n->n.length())
                .forEach(System.out::println);

    }
}

class MapFilterDemo{
    public static void main(String[] args) {
        List<Integer> l=List.of(12,29,28,23,25);

        l.stream()
                .filter(n->n%2==0)
                .map(n->n*n)
                .forEach(System.out::println);

        System.out.println("----------------");

        l.stream()
                .filter(n->n>20)
                .map(n->n+10)
                .forEach(n-> System.out.println(n));


        List<String> ls=List.of("Raja","Kannan","AmalRaj","Abishake");

        ls.stream()
                .filter(n->n.length()>=5)
                .map(n->n.toUpperCase())
                .forEach(System.out::println);

        l.stream()
                .filter(n->n%2==0)
                .map(n->n*n)
                .filter(n->100<n)
                .forEach(System.out::println);

    }
}
