package Serilization;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Employee implements Serializable{
    int id;
    String Name;

    Employee(int id,String Name){
        this.id=id;
        this.Name=Name;
    }
}
public class EmployeeProblem {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Employee e1=new Employee(1,"pothyes" );
        Employee e2=new Employee(2, "Arjun");

        FileOutputStream fos=new FileOutputStream("EmployeeProblem.txt");
        ObjectOutputStream oos=new ObjectOutputStream(fos);

        oos.writeObject(e1);
        oos.writeObject(e2);

        System.out.println("Serilization Successfully");

        FileInputStream fis=new FileInputStream("EmployeeProblem.txt");
        ObjectInputStream ois=new ObjectInputStream(fis);

        Employee obj1=(Employee)ois.readObject();
        Employee obj2=(Employee)ois.readObject();

    }
}
