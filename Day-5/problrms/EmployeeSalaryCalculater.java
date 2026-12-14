import java.util.Scanner;

class Employee{
   
    void calculateBonous(){

    }
}
class manager extends Employee{
     double basicSalary;
    manager(double basicSalary){
        this.basicSalary=basicSalary;
    }
    void calculateBonous(){
        double bonous=0.5*basicSalary;
        System.out.println("Bonous amount  :  "+bonous);
        double finalSalry=bonous+basicSalary;
        System.out.println("final salaey  : "+finalSalry);
    }
    
}
class developer extends Employee{
    double basicSalary;
    developer(double basicSalary){
        this.basicSalary=basicSalary;
    }
    void calculateBonous(){
        double bonous=0.2*basicSalary;
        System.out.println("Bonous amount  :  "+bonous);
        double finalSalry=bonous+basicSalary;
        System.out.println("final salaey  : "+finalSalry);
    }
}

public class EmployeeSalaryCalculater {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("enter a 1.Manager 2.Developer");
        int n=scan.nextInt();
        Employee e;
        
        double salary;

        switch(n){
            case 1:
                System.out.println("Enter a manager Salary : ");
                salary=scan.nextDouble();
                e=new manager(salary);
                e.calculateBonous();  
                break;
            case 2:
                 System.out.println("Enter a Developer Salary : ");
                salary=scan.nextDouble();
                e=new developer(salary);
                e.calculateBonous();  
                break;
            default:
                System.out.println("error");

        }
    }

}
