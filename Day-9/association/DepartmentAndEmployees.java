class Employee{
    String EmployeName;
    String Id;
    Employee(String EmployeName,String Id){
        this.EmployeName=EmployeName;
        this.Id=Id;
    }
    void Detail(){
        System.out.println("Employee Name : "+EmployeName);
        System.out.println("Employee Id : "+Id);
    }
}


class Department{
    String DepartmentName;
    Employee e;
    Department(String DepartmentName,Employee e){
        this.DepartmentName=DepartmentName;
        this.e=e;
    }
    void Details(){
        System.out.println("Department name : "+DepartmentName);
        e.Detail();
    }
}

public class DepartmentAndEmployees {
    public static void main(String[] args) {
        Employee e=new Employee("Pothyes", "001");
        Department d=new Department("MCA", e);
        d.Details();

        d=null;
        e.Detail();
        
        

        
    }
}
