import java.util.Scanner;

class InvalidException extends Exception{
    InvalidException(String Message){
        super(Message);
    }
}

 class Student{
        int Id;
        String Name;
        int Mark;
            
        
        Student s[]=new Student[5];
        void AddStudent() throws InvalidException{
            Scanner scan=new Scanner(System.in);
            int i=0;
            
             for( i=0;i<s.length;i++){
                System.out.println("Enter a ID");
                s[i].Id=scan.nextInt();
               
                System.out.println("Enter a Name");
                s[i].Name=scan.nextLine();
                System.out.println("Enter a Mark");
                s[i].Mark=scan.nextInt(); 
             }
            }
        

        
    }


public class StudentManagement {  
    public static void main(String[] args) {
        Student s[]=new Student[100];
        Scanner scan=new Scanner(System.in);
       int n;
        do{
        
        System.out.println("=====Student Management======");
        System.out.println("1.Add Student");
        System.out.println("2.Display Student ");
        System.out.println("3.Search Student");
        System.out.println("4.Update Student");
        System.out.println("5.Delete Student");
        System.out.println("6.Find Topper");
        System.out.println("7.Exit");
        n=scan.nextInt();
        Student s1=new Student();

        switch(n){
            case 1:
                try{
                    int j=0;
                    j=j+1;
                    s[j].AddStudent();
                }catch(InvalidException e){
                    System.out.println(e.getMessage());
                }
                 break;
        }
        }while(n!=7);
    }
}


