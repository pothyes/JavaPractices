import java.util.Scanner;

class Student{
    String StudentName;
    String Id;
    Student(String StudentName,String Id){
        this.StudentName=StudentName;
        this.Id=Id;
    }
    void DisplayDetails(){
        System.out.println("Student Name : "+StudentName);
        System.out.println("Student Id : "+Id);
    }

}
class Department{
    String CollegeName;
    String DepartmentName;
    Student s;

    Department(String CollegeName,String DepartmentName,Student s){
        this.CollegeName=CollegeName;
        this.DepartmentName=DepartmentName;
        this.s=s;
        
    }
    void DisplayDetails(){
        System.out.println("College Name : "+CollegeName);
        System.out.println("departMent Name : "+DepartmentName);
        s.DisplayDetails();
    }
}


public class CollegeManagement {
    public static void main(String[] args) {
        
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a Student Name : ");
        String Name=scan.nextLine();
        System.out.println("Enter a Student Id");
        String Id=scan.nextLine();

        System.out.println("Enter a college Name ");
        String College=scan.nextLine();
        System.out.println("Enter a DepartMent Name ");
        String Department=scan.nextLine();
        Student s=new Student(Name, Id);
        Department d=new Department(College, Department, s);
        d.DisplayDetails();
        d=null;
        

       // s.DisplayDetails();
    }
}
