

import java.util.Scanner;

class student{
    int id;
    String Name;

    void SetData(int id,String Name){
        this.id=id;
        this.Name=Name;
    }

    void display(){
        System.out.println("..STUDENT DETAILS...");
        System.out.println("Student id : "+id);
        System.out.println("Student Nmae : "+Name);
    }

    public class Display {
    }
}
public class Sample {
    public static void main(String args[]){
        Scanner scan=new Scanner(System.in);
        student s[]=new student[2];
        String name=null;
         int id=0;
        for(int i=0;i<s.length;i++){
            s[i]=new student();
            System.out.println("Enter a id :");
            id=scan.nextInt();
            scan.nextLine();
            System.out.println("Enter a Name :");
            name=scan.nextLine();
            s[i].SetData(id, name);
        }
        for(int i=0;i<s.length;i++){

            
            s[i].display();

        }
    }
}
