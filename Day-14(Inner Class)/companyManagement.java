import java.util.Scanner;

class company{
    String CompanyName="ABC company";

    static class Employee{
        int EmployeeId;
        String EmployeeName;

        Employee (int EmployeeId,String EmployeeName){
            this.EmployeeId=EmployeeId;
            this.EmployeeName=EmployeeName;
        }

        void DisplayDetails(){
            company c=new company();
            System.out.println("====DETAILS====");
            System.out.println("Company Name : "+c.CompanyName);
            System.out.println("Employee Id : "+EmployeeId);
            System.out.println("Employee Name : "+EmployeeName);
        }
    }
}


public class companyManagement {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enetr a Employee ID");
        int id=scan.nextInt();
        scan.nextLine();
        System.out.println("Enter a Employee Name ");
        String Name=scan.nextLine();
        
        company.Employee e=new company.Employee(id, Name);
        e.DisplayDetails();
    }
}
