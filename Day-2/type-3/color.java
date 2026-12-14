import java.util.Scanner;

public class color {
    public static void main(String[] args) {
        System.out.println("your favourite color is "+fav_color());
    }
    public  String fav_color(){
        Scanner scan=new Scanner(System.in);
        String color=scan.nextLine();
        color ob=new color();
        return ob.color();
    }
}
