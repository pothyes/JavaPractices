import java.util.Scanner;

class member{
    int days;
    String name;
    member(int days,String name){
        this.days=days;
        this.name=name;
    }
    void calculateFine(){

    }
}
class student extends member{
    student(int days,String name){
        super(days,name);
    }
    void calculateFine(){
        int fine=days*2;
        System.out.println("student name : "+name);
        System.out.println("days late : "+days);
        System.out.println("Fine amount : "+fine);
    }
}
class teacher extends member{
    teacher(int days,String name){
        super(days,name);
    }
    void calculateFine(){
           double fine;
        System.out.println("Teacher name : "+name);
        if(days>3){
         fine=days*5;
         System.out.println("days late : "+days);
         System.out.println("fine Amount :"+fine);
        }
        else{
            System.out.println("No fine");
        }
    }
}

public class LibraryFineCalculater {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a name : ");
        String name =scan.nextLine();
        System.out.println("Enter the days of late : " );
        int days=scan.nextInt();
        System.out.println("1.student 2.teacher ");
        int n=scan.nextInt();
        member m;
        switch(n){
            case 1:
                m=new student(days, name);
                m.calculateFine();
                break;
            case 2:
                m=new teacher(days, name);
                m.calculateFine();
                break;
            default:
                System.out.println("error");
        }
    }
}
