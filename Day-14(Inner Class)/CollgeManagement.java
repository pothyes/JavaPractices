import java.util.Scanner;



class college{
    String collegName="Rama Krishna College of Arts And Science";

    class Student{
        int StudentId;
        String StudentName;
        int Mark;

        Student(int StudentId,String StudentName,int Mark){
            this.Mark=Mark;
            this.StudentId=StudentId;
            this.StudentName=StudentName;
        }
        void DisplayDetails(){
            System.out.println("College : "+collegName);
            System.out.println("Student Id  :  "+StudentId);
            System.out.println("Student Name : "+StudentName);
            System.out.println("Student Mark : "+Mark);
        }
    }
}


public class CollgeManagement {
    public static void main(String[] args) {
         Scanner scan=new Scanner(System.in);
       
        System.out.println("Enter a Number of Student");
        int n=scan.nextInt();
         college c=new college();
        college.Student s[]=new college.Student[n];
         int id=0;int Mark=0;
         String name = null;
       for(int i=0;i<n;i++){
       
        System.out.println("Enter  a ID");
       id=scan.nextInt();
       scan.nextLine();
        System.out.println("Enter a Student Name");
         name=scan.nextLine();
        System.out.println("Enter a Mark ");
        Mark=scan.nextInt();
         s[i]=c.new Student(id, name, Mark);
      
       }
       for(int i=0;i<n;i++){
        System.out.println("====details====");
          
          s[i].DisplayDetails();
       }

       int highestMark=s[0].Mark;
       int temp=0;
       for(int i=1;i<n;i++){
        if(highestMark<s[i].Mark){
            highestMark=s[i].Mark;
            temp=i;
        }
    }
        System.out.println("=====Highest Mark====");
       
        System.out.println("Student ID : "+s[temp].StudentId);
        System.out.println("Student name : "+s[temp].StudentName);
         System.out.println("Student Name : "+s[temp].Mark);
        
       
    }
}
