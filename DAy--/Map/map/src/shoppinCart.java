import java.util.ArrayDeque;

public class shoppinCart {
    public static void main(String[] args) {
        ArrayDeque<String> cart=new ArrayDeque<>();

        cart.addFirst("Mobile");
        cart.addFirst("Pc");
        cart.addLast("Bag");
        cart.add("Mouse");

        System.out.println(cart);

        cart.removeFirst();
        cart.removeLast();

        System.out.println(cart);
    }
}
