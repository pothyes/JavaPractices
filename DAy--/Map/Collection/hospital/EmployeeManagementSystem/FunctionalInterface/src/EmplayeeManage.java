import java.util.ArrayList;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;

interface DisplayDemo{
    public void Display();
}

class Employee{
    int EmployeeId;
    String EmployeeName;
    String Department;
    int Salary;
    int Experince;

    Employee(int EmployeeId,String EmployeeName,String Department,int Salary,int Experince){
        this.EmployeeId=EmployeeId;
        this.EmployeeName=EmployeeName;
        this.Department=Department;
        this.Salary=Salary;
        this.Experince=Experince;
    }

    @Override
    public String toString() {
        return  " Name       : "+EmployeeName +" \n" +
                " EmployeeId : "+EmployeeId + " \n" +
                " Department : "+Department + " \n"+
                " Salary     : "+Salary+" \n"+
                "Experience  : "+Experince;

    }
}
public class EmplayeeManage {
    public static void main(String[] args) {

        ArrayList<Employee> emp=new ArrayList<>();
        emp.add(new Employee(100,"pothyes","IT",15000,3));
        emp.add(new Employee(101,"Anand","Developer",12000,2));
        emp.add(new Employee(102,"RajaKannan","IT",17000,1));
        emp.add(new Employee(103,"ManiKandan","SupportEnginer",120000,2));

        DisplayDemo d=()-> System.out.println(emp);
        d.Display();

        System.out.println("-----------------------------");

        Predicate<Employee> e=(em)->em.Salary>13000;

        for(Employee Amount:emp){
            if(e.test(Amount)){
                System.out.println(Amount);
            }
        }

        System.out.println("--------------------------------");

        Predicate<Employee> p=(e1)->e1.Department.equals("IT")&&e1.Experince>2;
        for(Employee employee:emp){
           if( p.test(employee)){
               System.out.println(employee);
           }
        }

        System.out.println("---------------------------");

        Function<Employee,Integer> f=(e1)->e1.Salary/12;
        for(Employee salary:emp){
            System.out.println(salary.EmployeeName+" : "+  f.apply(salary));
        }

        System.out.println("----------------------------");

        BiFunction<Employee,Integer,Double> bf=(e1,e2)->{
            Double SalaryIncrement= e1.Salary*0.5;
            Double ToatalSalary=e1.Salary+SalaryIncrement;
            return ToatalSalary;
        };

        for(Employee employee:emp){
            System.out.println( employee.EmployeeName+" : "+bf.apply(employee,employee.Salary)+"    Increment percentage : "+0.5);


        }





    }
}
