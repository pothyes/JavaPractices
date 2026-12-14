import java.util.*;

class Employee implements Comparable<Employee>{
    Integer EmployeeId;
    String Name;
    Integer Salary;
    String Department;

    Employee(Integer EmployeeId,String Name,Integer Salary,String Department){
        this.EmployeeId=EmployeeId;
        this.Name=Name;
        this.Salary=Salary;
        this.Department=Department;
    }
    public int compareTo(Employee e){
        return EmployeeId.compareTo(e.EmployeeId);
    }

    @Override
    public String toString() {
        return " Employee ID : "+ EmployeeId+
                " Name : "+Name+
                " Salary : "+Salary+
                " DepartMent : "+Department;
    }
}

class SortByName implements Comparator<Employee>{
    public int compare(Employee e1,Employee e2){
        return e1.Name.compareTo(e2.Name);
    }
}
class SortBySalary implements Comparator<Employee>{
    public int compare(Employee e1,Employee e2){
        return e1.Salary.compareTo(e2.Salary);
    }
}


public class EmployeeManagementSystem {
    public static void main(String[] args) {

        List<Employee> l = new ArrayList<>();
        l.add(new Employee(101, "Arjun", 10000, "PCP Developer"));
        l.add((new Employee(103, "Abhimanyu", 25000, "JAVA Developer ")));
        l.add(new Employee(102, "Balachandran", 70000, "Full Stack Developer"));
        l.add(new Employee(106, "Karnan", 6000, "Cleaner"));

        Collections.sort(l);
        System.out.println("Compare Based On ID : " + l);

        Collections.sort(l, new SortByName());
        System.out.println("Compare Based On Name : " + l);

        Collections.sort(l, new SortBySalary());
        System.out.println("Compare Based On Salary : " + l);

        Iterator<Employee> it=l.iterator();

        while (it.hasNext()){
                Employee e=it.next();
            System.out.println(" Employee ID : "+ e.EmployeeId+
                    " Name : "+e.Name+
                    " Salary : "+e.Salary+
                    " DepartMent : "+e.Department);
        }

        System.out.println("Enter ID (Remove )");
        Scanner scan=new Scanner(System.in);
        int id=scan.nextInt();
        Iterator<Employee> itRemove=l.iterator();
        while (itRemove.hasNext()){
            Employee e=itRemove.next();
            if(id==e.EmployeeId){
                itRemove.remove();
                System.out.println("Remove SuccessFully ");
            }
        }
        Iterator<Employee> itAfterDisplay=l.iterator();
        while (itAfterDisplay.hasNext()){
            Employee e=itAfterDisplay.next();
            System.out.println(" Employee ID : "+ e.EmployeeId+
                    " Name : "+e.Name+
                    " Salary : "+e.Salary+
                    " DepartMent : "+e.Department);
        }
        Iterator<Employee>itAdd=l.iterator();
        System.out.println("Enter ID ");
        int Id=scan.nextInt();
        scan.nextLine();
        System.out.println("Enter a Name : ");
        String Name=scan.nextLine();

        System.out.println("Enter a Salary");
        int Salary=scan.nextInt();
        scan.nextLine();
        System.out.println("Enter a Department");
        String Department=scan.nextLine();

        boolean NotExits=false;


        while (itAdd.hasNext()){
            Employee e =itAdd.next();
            if(e.EmployeeId!=id) {
                NotExits = true;
            }
        }
        if(NotExits){
            l.add(new Employee(Id,Name,Salary,Department));
            System.out.println("Employee Added SuccessaFully");
        }else{
            System.out.println("Employee Id Already taken");
        }

        System.out.println(l);

        Iterator<Employee> itSearch=l.iterator();
        System.out.println("Enter a ID : (Search)");
        int ID=scan.nextInt();
        while (itSearch.hasNext()){
            Employee e=itSearch.next();
            if(e.EmployeeId==ID){
                System.out.println("Emploue id FIndsed");
                System.out.println(e);
                break;
            }
        }
    }

}
