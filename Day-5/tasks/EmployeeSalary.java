package tasks;

import java.util.Scanner;

class Employee{
    String name;
    double bonous;
    double salary;
    Employee(String name,double bonous,double salary){
        this.name=name;
        this.bonous=bonous;
        this.salary=salary;
    }
    void calculateSalary(){

    }
}
class FullTimeEmployee extends Employee{
    FullTimeEmployee(String name,double bonous,double salary){
        super(name,bonous, salary);
    }
    void calculateSalary(){
        System.out.println(".....Full Time Employee.....");
        System.out.println("Employe Name : "+name);
        double increment=bonous*salary;
        System.out.println("Your Increment : "+ increment);
        double newSalary=increment+salary;
        System.out.println("New salary : "+newSalary);


    }
}
class PartTimeEmployee extends Employee{
  PartTimeEmployee(String name,double bonous,double salary){
        super(name,bonous, salary);
    }
    void calculateSalary(){
        System.out.println(".....Full Time Employee.....");
        System.out.println("Employe Name : "+name);
        double increment=bonous*salary;
        System.out.println("Your Increment : "+ increment);
        double newSalary=increment+salary;
        System.out.println("New salary : "+newSalary);
        
    }
}
class Intern extends Employee{
    Intern(String name,double bonous,double salary){
        super(name,bonous, salary);
    }
    void calculateSalary(){
        System.out.println(".....Full Time Employee.....");
        System.out.println("Employe Name : "+name);
        double increment=bonous*salary;
        System.out.println("Your Increment : "+ increment);
        double newSalary=increment+salary;
        System.out.println("New salary : "+newSalary);
        
    }
}


public class EmployeeSalary {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
         System.out.println("Enter a EmplueeName name");
         String name=scan.nextLine();
        
        System.out.println("1.Full time Employee  2. partTime Employee 3.Intern");
        int n=scan.nextInt();
       
        
       
        double bonous;

        Employee e;
        if(n==1){
            System.out.println("FUll Time Employee");
            bonous=0.3;
            System.out.println("Enter a current salary");
            double salary=scan.nextDouble();
            e=new FullTimeEmployee(name, bonous, salary);
            e.calculateSalary();
        }
        else if(n==2){
             System.out.println("Part Time Employee");
            bonous=0.2;
            System.out.println("Enter a current salary");
            double salary=scan.nextDouble();
            e=new PartTimeEmployee(name, bonous, salary);
            e.calculateSalary();
        }
        else if(n==3){
             System.out.println("Intern Employee");
            bonous=0.1;
            System.out.println("Enter a current salary");
            double salary=scan.nextDouble();
            e=new Intern(name, bonous, salary);
            e.calculateSalary();
        }


    }
}
