 class EmployeeManage {
    private String EmployeeId;
    private  String EmployeeName;
    private  double Salary;
    String Department;

    EmployeeManage(String EmployeeId,String EmployeeName,double Salary,String Department){
        this.Department=Department;
        this.EmployeeId=EmployeeId;
        this.EmployeeName=EmployeeName;
        this.Salary=Salary;

        Display();
    }

    public void setEmployeeId(String employeeId) {
        EmployeeId = employeeId;
    }

    public String getEmployeeId() {
        return EmployeeId;
    }

    public void setEmployeeName(String employeeName) {
        EmployeeName = employeeName;
    }

    public String getEmployeeName() {
        return EmployeeName;
    }

    public void setSalary(double salary) {
        if(Salary<0){
            System.out.printf("Salary is Error");
        }
        else{
            this.Salary=salary;
        }
    }

    public double getSalary() {
        return Salary;
    }

    public void setDepartment(String department) {
        Department = department;
    }

    public String getDepartment() {
        return Department;
    }

    void Display(){
        System.out.println("Employee ID : "+this.EmployeeId);
        System.out.println("Employee NAme : "+EmployeeName );
        System.out.println("Employye Salary : "+ Salary);
        System.out.println("Employee Department : " + Department);

    }
}


public class Employee{
    public static void main(String []args){
        EmployeeManage e1=new EmployeeManage("101","Raja",10000,"IT");


    }
}
