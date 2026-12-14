import java.util.Scanner;

class info{
        Scanner scan=new Scanner(System.in);
         System.out.println("Enter your id");
        int id=scan.nextInt();
        System.out.println("Enter a name");
        String name=scan.nextLine();
        System.out.println("Enter your salary");
        double salary=scan.nextDouble();

}
public class employee {
    public static void main(String[] args) {
       info obj=ret_employee();
       System.out.println("employe id : "+obj.id);
       System.out.println("employee name : "+obj.name);
       System.out.println("employee salary : "+obj.salary);
       
    
    }
    public static info ret_employee(){
        
        info objinfo=new info();
        return objinfo;

    }
}
