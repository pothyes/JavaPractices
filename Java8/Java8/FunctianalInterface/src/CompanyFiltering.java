import java.util.ArrayList;
import java.util.function.Predicate;

class Employee{
    int ID;
    String Name;
    String Department ;
    int Salary;

    Employee(int ID,String Name,String Department ,int Salary){
        this.ID=ID;
        this.Name=Name;
        this.Department=Department;
        this.Salary=Salary;
    }

    @Override
    public String toString() {
        return Name+"  " +ID+"  "+Department;
    }
}

public class CompanyFiltering {
    public static void main(String[] args) {
        ArrayList<Employee> emp=new ArrayList<>();
        emp.add(new Employee(1,"Pothyes","IT",15000));
        emp.add(new Employee(1,"RAja","IT",10000));
        emp.add(new Employee(2,"Arjun","IT",12000));

        System.out.println(emp);

        Predicate<Employee> FilterDepartment=(e)->e.Department.equals("IT");
        Predicate<Employee> FilterSalary=( e)->e.Salary>11000;

        Predicate<Employee> Ressult=FilterDepartment.and(FilterSalary);
        for(Employee Temp:emp){
            System.out.println(Ressult.test(Temp));
        }

    }

}
