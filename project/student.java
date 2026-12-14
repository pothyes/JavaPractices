import java.util.Scanner;

public class student{
        String id,StudentName;
        int mark1,mark2,mark3;
        double total,average;
        String grade;
        

     Scanner scan=new Scanner(System.in);
        public void details(){
           
            
            System.out.println("Enter a id");
            id=scan.nextLine();
            System.out.println("Enter a student name");
            StudentName=scan.nextLine();
            System.out.println("Enter a student mark");
            mark1=scan.nextInt();
            mark2=scan.nextInt();
            mark3=scan.nextInt();
        }
        public double total(){
            total=mark1+mark2+mark3;
            return total;
        }

        public double average(){
            average=total/3;
            return average;
        }

        public void grade(){
            String grade="";
            if(average>90){
                grade="a";
                System.out.println("Grade : " +grade );
            }
            else if(average>75 && average<=90){
                 grade="b";
                System.out.println("Grade : " +grade );
            }
            else if(average>60 && average<=75){
                 grade="c";
                System.out.println("Grade : " +grade );
            }
            else if(average>50 && average<=60){
                 grade="d";
                System.out.println("Grade : " +grade );
            }
            else{
                grade="Fail";
                System.out.println("Grade : "+grade);
            }
        }
        public void result(){
            total();
            average();
            System.out.println("Studen id : "+id);
            System.out.println("Student name : "+StudentName);
            System.out.println("Total Marks : "+total);
            System.out.println("Average : " +average);
            grade();
        }

    public static void main(String args[]){
        student obj=new student();
        Scanner scan=new Scanner(System.in);
        int n;
        
        
        do{
        System.out.println("    MENU    ");   
        System.out.println(".........");
        System.out.println("1.Add Details");
        System.out.println("2.Calculate Result");
        System.out.println("3.Display result");
        System.out.println("4.Exit");
        n =scan.nextInt();
        scan.nextLine();
         
        switch(n){
            case 1:
                obj.details();
                break;
            case 2:
                obj.total();
                obj.average();
                System.out.println("Result has been calulated");
                System.out.println("...................................");
                break;
            case 3:
                obj.result();
                break;
        }
        }while(n<4);
         scan.close();
    }
   
}