import java.util.Scanner;

class employee{
    double newSalary;
    double  calculateBonous(double salary){
        double bonous=1000;
        this.newSalary=salary+bonous;
        return newSalary;
    }
}
class manager extends employee{
    @Override
    double calculateBonous(double salary){
        double bonous=5000;
        this.newSalary=salary+bonous;
        return newSalary;
    }
}

public class Employee {
    public static void main(String args[]){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a your possesion 1.employee  2.manager");
        employee  m;

        String work=scan.nextLine();
        if(work.equals("Manager")){
            System.out.println("you are a manager");
            System.out.println("Enter a current salary");
            double salary=scan.nextDouble();
            m=new manager();
            System.out.println(m.calculateBonous(salary));
        }
        else{
            System.out.println("you are an Emplyee");
            System.out.println("Enter a current salary");
            double salary=scan.nextDouble();
            m=new employee();
            System.out.println(m.calculateBonous(salary));
        }
        scan.close();
        }
    }

