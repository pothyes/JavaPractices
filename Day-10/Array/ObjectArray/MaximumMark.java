package ObjectArray;

import java.util.Scanner;

class Student{
    int Id;
    String Name;
    int Mark;

    void setData(int Id,String Name,int Mark){
        this.Id=Id;
        this.Name=Name;
        this.Mark=Mark;
    }
    void Display(){
        System.out.println("Student ID   : "+Id);
        System.out.println("Student Name : "+Name);
        System.out.println("Student Mark : "+Mark);
    }
}

public class MaximumMark {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter no of Students:");
        int n=scan.nextInt();
        Student s[]=new Student[n];
        int Id,Mark;
        String Name;

        for(int i=0;i<n;i++){
            s[i]=new Student();
            System.out.println("Enter a Student Id");
            Id=scan.nextInt();
            scan.nextLine();
            System.out.println("Enter a Name :");
            Name=scan.nextLine();
            System.out.println("Enter a Student Mark");
            Mark=scan.nextInt();

            s[i].setData(Id, Name, Mark);
        }
        System.out.println("<<<Student Details >>>");
        for(int i=0;i<n;i++){
            s[i].Display();
        }
        int max=s[0].Mark;
       String  MaxName = null;
        for(int i= 1;i<n;i++){
            if(s[i].Mark>max){
                max=s[i].Mark;
                MaxName=s[i].Name;
                
            }
            }

        
        System.out.println("..................");
        System.out.println("Maximum Mark : "+max);
        System.out.println("Name : "+MaxName);

       
        
    }
}
