import java.util.Scanner;

public class Railway {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        String name = null;
        int age;
        
        try{
            try{
                System.out.println("Enter a Name ");
                name=scan.nextLine();
            }catch(Exception e){
                System.out.println("Ivalid Name");
            }
            System.out.println("Enter a age");
            age=scan.nextInt();
            System.out.println("Name : "+name);
            System.out.println("Age : "+age);

        }catch(Exception e){
            System.out.println("Invalid age");
            System.out.println(e);
        }
        finally{
            System.out.println("Process completed");
        }
    }
}
