import java.util.Scanner;

class Employee{
   private String name;
    private double Salary;

    public  void setSalary(double Salary){
        if(Salary<100000 && Salary>10000){
            this.Salary=Salary;
        }
        else{
            System.out.println("Not set");
        }
    }
    public double getSalary(){

        return Salary;
    }
    public void setName(String name){
        this.name=name;
    }

    public String getName(){
        return name;
    }
}


public class family {
    public static void main(String[] args) {
        Employee e=new Employee();
        Scanner scan=new Scanner(System.in);
        double Salary=scan.nextDouble();
        scan.nextLine();
          String name=scan.nextLine();
        e.setSalary(Salary);
      
        e.setName(name);
        System.out.println("Name : "+e.getName());
        System.out.println("Salary : "+e.getSalary());
    }
}
