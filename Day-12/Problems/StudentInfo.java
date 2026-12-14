import java.util.Scanner;

class student{
    String Name;
    int marks;
    int RegisterNumber;

    student(String Name,int marks,int RegisterNumber){
        this.Name=Name;
        this.marks=marks;
        this.RegisterNumber=RegisterNumber;

        System.out.println("Student Name : "+Name);
        System.out.println("Marks : "+marks);
        System.out.println("Register Number : "+RegisterNumber);

    }
}




public class StudentInfo {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        String Name=null;
        int RegisterNumber=0,marks = 0;
        try{
        System.out.println("Enter a Student name ");
        Name=scan.nextLine();
        System.out.println("Enter a Student Mark :");
        marks=scan.nextInt();
        System.out.println("Enter a Register Number : ");
        RegisterNumber =scan.nextInt();
        student s=new student(Name, marks, RegisterNumber);

        }catch (Exception e){
            System.out.println("Invalid : "+e);
        }
        finally{
            System.out.println("Process Has Been completed");
        }
        
    }
}
