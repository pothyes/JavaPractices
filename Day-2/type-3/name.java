import java.util.Scanner;

public class name {
    public static void main(String args[]){
        System.out.println("your name is "+names());
        
    }
    public static String names(){
        Scanner scan=new Scanner(System.in);
        String name=scan.nextLine();
        scan.close();
        return name;
        
    }
}
