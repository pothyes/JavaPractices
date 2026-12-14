import java.util.Scanner;

class Employee{
    String name;
    double salary;
    public Employee apply_bonus(String rating){
        this.name=name;
        this.salary=salary;
        return this ;
    }
}

public class payroll_system {
    public static void main(String args[]){
        System.out.println("enter a employee name");
        Scanner scan=new Scanner(System.in);
        String name=scan.nextLine();
        System.out.println("enter a salary");
        double salary=scan.nextDouble();
        scan.nextLine();
        System.out.println("Enter a rating 1.excellent 2.good  3.bad");
        String rating=scan.nextLine();
         double bonous=0;
         double new_salary=0;

        if(rating.equals("excellent")){
            bonous=salary*0.20;
             new_salary=bonous+salary;
            System.out.println("the bonous:"+bonous);
            System.out.println("increment salary"+new_salary);
        }
        else if(rating.equals("good")){
            bonous=salary*0.10;
            new_salary=bonous+salary;
            System.out.println("the bonous"+bonous);
            System.out.println("increment salary"+new_salary);
        }
        else{
            System.out.println("no bonous");
        }

    }
}
