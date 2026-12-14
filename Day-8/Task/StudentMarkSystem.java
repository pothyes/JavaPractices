package Task;

import java.util.Scanner;

class student{
    private  String name;
    private double mark;

    void setName(String name){
        this.name=name;
    }

    String getName(){
        return name;
    }
    void setMark(double mark){
        if(mark>0 && mark>=100){
            this.mark=mark;
        }
        else{
            System.out.println("Invalid Input");
        }
    }

    double getmark(){
        return mark;
    }

    void display(){
       // student s=new student();
        System.out.println("Name : "+name);
        System.out.println("Mark : "+mark);
    }
}


public class StudentMarkSystem {
    public static void main(String[] args) {
        student s=new student();
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a student Name : ");
        String name=scan.nextLine();
        s.setName(name);
        
        System.out.println("Enter a mark");
        double mark=scan.nextDouble();
        s.setMark(mark);;

        s.display();

        
        
    }
}
