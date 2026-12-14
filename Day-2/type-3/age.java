import java.util.Scanner;
public class age {
    public static void main(String[] args) {
            System.out.println("your age is "+age());
    }
    public static int age(){
        Scanner scan=new Scanner(System.in);
        System.out.println("enter your age");
        int age=scan.nextInt();
        return age;
    }
}
