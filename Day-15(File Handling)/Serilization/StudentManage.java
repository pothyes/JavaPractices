package Serilization;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;


class Student implements Serializable{
    int id;
    String Name;
    String Department;
    int Marks;

    Student(int id,String Name,String Department,int Marks){
        this.id=id;
        this.Name=Name;
        this.Department=Department;
        this.Marks=Marks;
    }
}


public class StudentManage {
    public static void main(String[] args) throws IOException,ClassNotFoundException{
        Student s1=new Student(01, "Aakash", "Biology", 99);
        Student s2=new Student(02, "Arjun", "Computer Science", 94);
        Student s3=new Student(03, "Bala", "Arts and Science", 93);
        Student s4=new Student(04, "Janani", "Maths", 92);

        FileOutputStream fos=new FileOutputStream("StudentManage.txt");
        ObjectOutputStream oos=new ObjectOutputStream(fos);

        oos.writeObject(s1);
        oos.writeObject(s2);
        oos.writeObject(s3);
        oos.writeObject(s4);

        System.out.println("Serilizatiom Succesfully");


        //Deserilization

        FileInputStream fis=new FileInputStream("StudentManage.txt");
        ObjectInputStream ois=new ObjectInputStream(fis);

        Student obj1=(Student)ois.readObject();
        Student obj2=(Student)ois.readObject();
        Student obj3=(Student)ois.readObject();
        Student obj4=(Student)ois.readObject();

        System.out.println( "ID          : "+obj1.id);
        System.out.println("Name       : "+obj1.Name);
        System.out.println("Department : "+ obj1.Department);
        System.out.println("Marks      : "+obj1.Marks);

        System.out.println("-----------------------");
        System.out.println( "ID          : "+obj2.id);
        System.out.println("Name       : "+obj2.Name);
        System.out.println("Department : "+ obj2.Department);
        System.out.println("Marks      : "+obj2.Marks);

        System.out.println("-----------------------");
        System.out.println( "ID          : "+obj3.id);
        System.out.println("Name       : "+obj3.Name);
        System.out.println("Department : "+ obj3.Department);
        System.out.println("Marks      : "+obj3.Marks);

        System.out.println("----------------------");
        System.out.println( "ID          : "+obj4.id);
        System.out.println("Name       : "+obj4.Name);
        System.out.println("Department : "+obj4.Department);
        System.out.println("Marks      : "+obj4.Marks);


        System.out.println("DeSerilization SuccessFUlly");

    }
}
