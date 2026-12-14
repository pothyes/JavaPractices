package Task;

import java.util.Scanner;

class Employee{
    private String Name;
    private int Salary;

    void setName(String Name){
        this.Name=Name;
    }
    String getName(){
        return Name;
    }
    void setSalary(int Salary){
        if(Salary<0){
            System.out.println("Invalid Input");
        }
        else{
            this.Salary=Salary;
        }
    }
    int getSalry(){
        return Salary;
    }

}

public class EmployeeSalary {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        Employee e=new Employee();
        e.setName("raja");
        e.setSalary(1000);
        System.out.println("Name : "+e.getName());
        System.out.println("Salary :"+e.getSalry());
        
        
    }
}

