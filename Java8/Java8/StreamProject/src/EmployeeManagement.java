import java.util.ArrayList;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Scanner;

class Employee{
    int Id;
    String Name;
    String Department;
    int Age;
    int Salary;

    Employee(int Id,String Name,String Department,int Age,int Salary){
        this.Id=Id;
        this.Name=Name;
        this.Department=Department;
        this.Age=Age;
        this.Salary=Salary;
    }

    @Override
    public String toString() {
        return  "  Id         : "+Id +"\n"+
                "  Name       : "+Name +"\n"+
                "  Department : "+Department +"\n"+
                "  Age        : "+Age +"\n"+
                "  Salary     : "+Salary+"\n";
    }

    public int getSalary() {
        return Salary;
    }
}

public class EmployeeManagement {
    public static void main(String[] args) {
        ArrayList<Employee>emp =new ArrayList<>();
        Scanner scan=new Scanner(System.in);
        emp.add(new Employee(101,"pothyeswaran","IT",22,35000));
        emp.add(new Employee(103,"Ramu","IT",24,39000));
        emp.add(new Employee(102,"Anand","Security",27,55000));
        emp.add(new Employee(104,"Aravindh","ProductManager",31,67000));
        emp.add(new Employee(106,"Aakash","IT",20,34000));
        emp.add(new Employee(105,"BalaKumar","IT",19,31000));
        emp.add(new Employee(107,"Vishnu","Sales",29,29000));
        emp.add(new Employee(108,"Manivanan","Developer",27,15000));
        int choose;
        do {
            System.out.println("================Employee Analytics==============");
            System.out.println("1.Display Employees");
            System.out.println("2.Employee in IT");
            System.out.println("3.Salary Greater than 30000");
            System.out.println("4.Employee Names ");
            System.out.println("5.Sort By Salary");
            System.out.println("6.Highest Salary");
            System.out.println("7.Lowest Salary");
            System.out.println("8.Count IT Employees");
            System.out.println("9.Average Salary");
            System.out.println("10.Uniqe Departments");
            System.out.println("11.Any Match Salary above 50000");
            System.out.println("12.All Match Salary Above 20000");
            System.out.println("13.Department wise Details");
            System.out.println("14.Exit");
            System.out.print("Enter Your Choose :  ");
            choose=scan.nextInt();


            switch (choose){
                case 1:
                    System.out.println("===========Employee Details===========");
                    emp.stream()
                            .forEach(System.out::println);
                    break;

                case 2:
                    System.out.println("=============Employee From IT==============");
                    emp.stream()
                            .filter(e->e.Department.equalsIgnoreCase("IT"))
                            .forEach(e-> System.out.println(e.Name+ " : " +e.Department));
                    break;

                case 3:
                    System.out.println("==========Employee Greater than Salary 30000============");
                    emp.stream()
                            .filter(e->e.Salary>30000)
                            .forEach(e-> System.out.println(e.Name + " : "+e.Salary));
                    break;
                case 4:
                    System.out.println("==========Employee Names==========");
                    emp.stream()
                            .forEach(e-> System.out.println(e.Name));
                    break;

                case 5:
                    System.out.println("=============sorted Salary==============");
                    emp.stream()
                            .sorted((e1,e2)->Integer.compare(e1.Salary,e2.Salary))
                            .forEach(e-> System.out.println(e.Name + " : "+e.Salary));
                    break;

                case 6:
                    System.out.println("=============Maximum Salary============");
                    Optional<Employee> MaximumSalary =  emp.stream()
                            .max((e1,e2)->Integer.compare(e1.Salary,e2.Salary));
                    System.out.println("Maximum Salary : "+ MaximumSalary);
                    break;

                case 7:
                    System.out.println("============Lowest Salary===============");
                    Optional<Employee> LowestSalary =  emp.stream()
                            .min((e1,e2)->Integer.compare(e1.Salary,e2.Salary));
                    System.out.println("Maximum Salary : "+ LowestSalary);
                    break;

                case 8:
                    System.out.println("============Count IT Employees=========");
                    long total=emp.stream()
                            .filter(e->e.Department.equalsIgnoreCase("IT"))
                            .count();
                    System.out.println("Total IT Employess : "+total);
                    break;

                case 9:
                    System.out.println("=============Avareage salary===============");

                    OptionalDouble Avg=emp.stream()
                            .mapToDouble(e->e.Salary)
                            .average();
                    System.out.println("Average Salary : "+Avg);
                    break;

                case 10:
                    System.out.println("==========Uniqe Deoartments==========");

                    emp.stream()
                            .map(e->e.Department)
                            .distinct()
                            .forEach(System.out::println);
                    break;

                case 11:
                    System.out.println("=======Any employee Salary Greater 50000 ============");

                    boolean AnyMatch =emp.stream()
                            .anyMatch(e->e.Salary>50000);
                    System.out.println("Any Match : "+AnyMatch);
                    break;

                case 12:
                    System.out.println("========Salary Employee Greater 20000============");
                    boolean Allmatch=emp.stream().allMatch(e -> e.Salary>20000);
                    System.out.println("All Match : "+Allmatch);
                    break;

                case 13:
                    System.out.println("===========Department Wise Employess==========");

                    emp.stream()
                            .map(e->e.Department)
                            .sorted()
                            .forEach(e-> System.out.println(e.toUpperCase()));
                    break;

                case 14 :
                    System.out.println("Exit sucessfully");
                    break;

                default:
                    System.out.println("Please choose Correct Option");

            }

        }while (choose!=14);

    }
}
