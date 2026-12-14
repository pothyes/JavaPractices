import java.util.Scanner;

class student{
    private int marks;
    private String Name;

    public void setMarks(int marsks){
    this.marks=marks;
    }
   public  int getMarks(){
        return marks;
    }

class BasicEncapsulation{
    public static void main(String args[]){
        student s=new student();
        s.setMarks(95);
        if(s.getMarks()>0 && 100<s.getMarks()){
            System.out.println("Student mark is : "+s.getMarks());
        }
        else{
            System.out.println("Dont update marks");
        }
    }
}
}