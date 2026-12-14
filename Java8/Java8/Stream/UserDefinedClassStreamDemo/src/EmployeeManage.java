import java.util.*;

class Employee{
    int Id;
    String Name;
    String Department;
    int Age;
    int Salary;

    Employee(int Id,String Name,String Department,int Age,int Salary){
        this.Name=Name;
        this.Age=Age;
        this.Id=Id;
        this.Department=Department;
        this.Salary=Salary;
    }

    @Override
    public String toString() {
        return "ID         : "+Id +"\n"+
                "Name       : "+Name +"\n"+
                "Department : "+Department +"\n"+
                "Age        : "+Age +"\n"+
                "Salary     : "+Salary +"\n";
    }
}
public class EmployeeManage {
    public static void main(String[] args) {

        List<Employee> emp=new ArrayList<>();
        emp.add(new Employee(101,"pothyes","IT",22,52000));
        emp.add(new Employee(102,"Anand","IT",23,47000));
        emp.add(new Employee(103,"Bala","Tech Support",27,76000));
        emp.add(new Employee(104,"Deve","Software Developer",21,59000));
        emp.add(new Employee(105,"Joe","Sales",22,56000));


        System.out.println("Employee Details");
        emp.stream()
                .forEach(System.out::println);


        System.out.println("Employee Salary Above 50,000");
        emp.stream()
                .filter(e->e.Salary>=50000)
                .forEach(e-> System.out.println(e.Name));

        System.out.println("Employee Names");
        emp.stream()
                .map(e->e.Name)
                .forEach(System.out::println);


        System.out.println("Total Salary");

        int result=emp.stream()
                        .map(e->e.Salary)
                                .reduce(0,(a,b)->a+b);
        System.out.println("Total Salary : "+result);


        System.out.println("Minimum Salary");

        Optional<Employee> min=emp.stream()
                .min((e1,e2)->Integer.compare(e1.Salary,e2.Salary));

        System.out.println("Mininmum Salary : "+min);


        System.out.println("Maximu Slary ");
        Optional<Employee> max=emp.stream()
                .max((e1,e2)->Integer.compare(e1.Salary,e2.Salary));

        System.out.println("Maximum Salary : "+max);

        System.out.println("Sorted Based Salary");
        emp.stream()
                .sorted((e1,e2)->Integer.compare(e1.Salary,e2.Salary) )
                .forEach(System.out::println);

        System.out.println("Unique Department");

        Set<String> Emp=new HashSet<>();
        emp.stream()
                .filter(e->Emp.add(e.Department))
                .forEach(e-> System.out.println(e.Name+" : "+e.Department));

        System.out.println("Employee Salary Validation");

        boolean Nomatch =emp.stream()
                .noneMatch(e->e.Salary>40000);
        System.out.println("No MAtch : "+Nomatch);

        boolean allmatch =emp.stream()
                .allMatch(e->e.Salary>40000);
        System.out.println("all MAtch : "+allmatch);

        boolean anymatch =emp.stream()
                .anyMatch(e->e.Salary>40000);
        System.out.println("Any MAtch : "+anymatch);

        emp.stream()
                .filter(e->e.Department.equalsIgnoreCase("IT"))
                .filter(e->e.Salary>25000)
                .map(e->e.Name.toUpperCase())
                .sorted()
                .forEach(System.out::println);

        emp.stream()
                .filter(e->e.Department.equalsIgnoreCase("IT"))
                .filter(e->e.Salary>25000)
                .sorted(e->Comparator.comparingInt(e.Salary).reversed())
                .limit(1)
                .forEach(e-> System.out.println(e));



    }
}
