import java.util.Scanner;


class Student{
    int Id;
    String Name;
    int Marks;

    Student(int Id,String Name,int Marks){
        this.Id=Id;
        this.Name=Name;
        this.Marks=Marks;
    }
    class Display{
        void DisplayDetails(){
        System.out.println("ID    : "+Id);
        System.out.println("Name  : "+Name);
        System.out.println("Marks : "+Marks);
        }
    }   
}

public class StudentManagement {
   static int n;
   
    
    public static void main(String[] args)  {
        System.out.println("Enter  number Of Student Details");
        Scanner scan=new Scanner(System.in);
        n=scan.nextInt();
        Student s[]=new Student[n];
        int Id, Marks;
        String Name;
    

        for(int i=0;i<n;i++){
            System.out.println("Enter a Student Id ");
            Id=scan.nextInt();
            scan.nextLine();
            System.out.println("Enter a Student Name :");
            Name=scan.nextLine();
            System.out.println("Enter a Student Mark");
            Marks=scan.nextInt();

            s[i]=new Student(Id, Name, Marks);
        }
        System.out.println("..............................");
        for(int i=0;i<n;i++){
           Student.Display d=s[i].new Display();
           d.DisplayDetails();
        }
        int Max=s[0].Marks;
        int tempmax=0;
        for(int i=1;i<n;i++){
            if(Max<s[i].Marks){
                Max=s[i].Marks;
                tempmax=i;
            }
        }
            System.out.println("====Highest Mark Student Details===== ");
            System.out.println(s[tempmax].Id);
            System.out.println(s[tempmax].Name);
            System.out.println(s[tempmax].Marks);



        int min=s[0].Marks;
        int tempMin=0;
        for(int i=1;i<n;i++){
            if(min>s[i].Marks){
                min=s[i].Marks;
                tempMin=i;
            }
        }
        System.out.println("====Lowest Mark Student Details====");
        System.out.println(s[tempMin].Id);
        System.out.println(s[tempMin].Name);
        System.out.println(s[tempMin].Marks);

        scan.nextLine();
        System.out.println("Enter Search Name");
        String NameSearch=scan.nextLine();
        boolean found=false;
        int temp=0;
        for(int i=0;i<n;i++){
            if(s[i].Name.equals(NameSearch)){
                found=true;
                temp=i;
                break;
            }
        }
        try{
            if(found){
                System.out.println("Name Has Been Found");
                 Student.Display d=s[temp].new Display();
                    d.DisplayDetails();
            }
        }catch(StringIndexOutOfBoundsException e){
            System.out.println("Name Not Found");
        }
    
        

    }
    
   
}
