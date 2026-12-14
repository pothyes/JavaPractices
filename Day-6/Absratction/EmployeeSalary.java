package Absratction;

import java.util.Scanner;

abstract class Employee{
    String name;
    int id;
    Employee(String name,int id){
        this.name=name;
        this.id=id;
    }
    void details(){
         System.out.println("Employee id : "+id);
        System.out.println("Employee name :"+name);
    }
    abstract void calculateSalary();
}

class Manager extends Employee{
    Manager(String name,int id){
        super(name,id);
    }
    
    public void calculateSalary(){
         Scanner scan=new Scanner(System.in);
        System.out.println("Enter a working Days : ");
        int days=scan.nextInt();
        int PerDaysalary=1000;
        int Salary=PerDaysalary*days;
        System.out.println("the Salary Manager : "+Salary);
    }
}
class Developer extends Employee{
    Scanner scan=new Scanner(System.in);
    Developer(String name,int id){
        super(name,id);
    }
    
    public void calculateSalary(){
         
        System.out.println("Enter a working Days : ");
        int days=scan.nextInt();
        int PerDaysalary=750;
        int Salary=PerDaysalary*days;
        System.out.println("the Salary Developer : "+Salary);
    }
}


public class EmployeeSalary {
    public static void main(String[] args) {
        System.out.println("Enter a id ");
        Scanner scan=new Scanner(System.in);
        int id=scan.nextInt();
        scan.nextLine();
        System.out.println("Enter a name");
        String name=scan.nextLine();

        Employee e;
        System.out.println("1.Manager  2.developer");
        int n=scan.nextInt();
        if(n==1){
            e=new Manager(name, id);
            e.details();
            e.calculateSalary();
        }
        else if(n==2){
            e=new Developer(name, id);
            e.details();
            e.calculateSalary();
        }
        
    }
}
