import java.util.Scanner;

public class name {
    public static void main(String[] args) {
        name obj=new name();
        obj.my_name();
    }
    public void my_name(){
         Scanner scan=new Scanner(System.in);
          String name=scan.nextLine();
         
        System.out.println("my name"+name);
    }
}
