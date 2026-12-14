public class Employee {
    int EmployeeId=1;
    String EmployeeName="Arjun";
    class Salary{
        void SalaryCalculation(){
        double BasicSalary=10000;
        double Bonous=0.2*BasicSalary;

        double TotalSalary=Bonous+BasicSalary;
        System.out.println("EMployee ID : "+EmployeeId);
        System.out.println("Employee Name : "+EmployeeName);
        System.out.println("Totala Salary : "+TotalSalary);
        }
        
    }

    public static void main(String[] args) {
        Employee e=new Employee();
        Employee.Salary s =e.new Salary();
        s.SalaryCalculation(); 
    }
}
