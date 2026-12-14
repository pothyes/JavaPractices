import java.util.Scanner;

abstract class course{
    String courseName;
    double fee;
    course(String courseName,double fee){
        this.courseName=courseName;
        this.fee=fee;
    }
    abstract void courseType(String type);
    void showDetaisl(){
        System.out.println("Course name : "+courseName);
        System.out.println("Fee : "+fee);
    }
}
interface EnrollRules{
   boolean CheckId(String id);
   boolean CheckCourse(int count);
   boolean checkFee(double fee);
}
class  TechnicalCourse extends course implements EnrollRules{
    TechnicalCourse(String courseName,double fee){
        super(courseName, fee);
    }
    @Override
    void courseType(String type) {
        System.out.println("Course type : "+type);
    }

    @Override
    public boolean CheckId(String  id){
        if(id==null){
            return false;
        }
        else{
        return true;
        }
    }
    @Override
    public boolean CheckCourse (int count){
        if(count<3){
            return false;
        }
        else{
            return true;
        }
    }
    @Override
    public boolean checkFee(double fee) {
        if(fee<1000){
            return false;
        }
        else{
            return true;
        }
    }
   


}
class  NonTechnicalCourse extends course implements EnrollRules{
   NonTechnicalCourse(String courseName,double fee){
        super(courseName, fee);
    }
    @Override
    void courseType(String type) {
        System.out.println("Course type : "+type);
    }

    @Override
    public boolean CheckId(String  id){
        if(id==null){
            System.out.println(".....You have no id.....");
            return false;
        }
        else{
        return true;
        }
    }
    @Override
    public boolean CheckCourse (int count){
        if(count<3){
            System.out.println(".....You have more than 2 courses......");
            return false;
        }
        else{
            return true;
        }
    }
    @Override
    public boolean checkFee(double fee) {
        if(fee<1000){
            System.out.println("......You  must pay 1000.......");
            return false;
        }
        else{
            return true;
        }
    }
}



public class StudentCourseEnroll {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a id");
        String id=scan.nextLine();
        System.out.println("Enter a course name :");
        String courseName=scan.nextLine();
        System.out.println("Enter a enroll course");
        int enroll=scan.nextInt();

        System.out.println("Course is 1. technical  2.Non-Technical");
        int n=scan.nextInt();
         EnrollRules t;
        if(n==1){
            double fee=scan.nextDouble();
           t=new TechnicalCourse(courseName, fee);
           //t.courseType(courseName);
           t.checkFee(fee);
           t.CheckCourse(enroll);
           t.CheckId(id);
        }
        NonTechnicalCourse nt; 
        if(n==2){
            double fee=scan.nextDouble();
            nt=new NonTechnicalCourse(courseName,fee);
             t=new TechnicalCourse(courseName, fee);
          // t.courseType(courseName);
           t.checkFee(fee);
           t.CheckCourse(enroll);
           t.CheckId(id);
        }
        
        
    }
}
