import java.util.*;
import java.util.stream.Collectors;

class Employee{
    int Id;
    String Name;
    String Department;
    int Salary;

    Employee(int Id,String Name,String Department,int Salary){
        this.Id=Id;
        this.Name=Name;
        this.Department=Department;
        this.Salary=Salary;
    }

    public String getName() {
        return Name;
    }

    public String getDepartment() {
        return Department;
    }

    public int getSalary() {
        return Salary;
    }

    @Override
    public String toString() {
        return " Name        : "+Name+"\n"  +
                "ID          : "+Id+"\n"  +
                "Department  : "+Department+"\n"  +
                "Salary      : "+Salary+"\n" ;
    }
}

public class EmployeeManagement {
    public static void main(String[] args) {

        List<Employee> emp=new ArrayList<>();
        emp.add(new Employee(101,"pothyes","IT",52000));
        emp.add(new Employee(102,"Anand","IT",47000));
        emp.add(new Employee(103,"Bala","Tech Support",76000));
        emp.add(new Employee(104,"Deve","Software Developer",59000));
        emp.add(new Employee(105,"Joe","Sales",56000));


        emp.stream()
                .filter(e->e.Salary>50000)
                .forEach(System.out::println);

        System.out.println("=====Names========");
        List<String> name=emp.stream()
                .map(e->e.Name)
                .collect(Collectors.toList());
        System.out.println(name);

        System.out.println("========Unique Departments=======");

        HashSet<String> UniqeDepartments= (HashSet<String>) emp.stream()
                .map(Employee::getDepartment)
                        .collect(Collectors.toSet());
        System.out.println(UniqeDepartments);

        System.out.println();

        System.out.println("===========Group By Departments==========");

        Map<String,List<String>> Department=emp.stream()
                .collect(
                        Collectors.groupingBy(Employee::getDepartment,
                                Collectors.mapping(Employee::getName, Collectors.toList()))
                );
        System.out.println(Department);

        System.out.println("============Salary Based==============");

        Map<Boolean,List<String>> salry=emp.stream()
                .collect(
                        Collectors.partitioningBy(e->e.getSalary()>50000,
                                Collectors.mapping(Employee::getName,
                                        Collectors.toList()))
                );
        System.out.println(salry);




    }
}


