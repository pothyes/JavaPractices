package Employee;

import java.io.File;
//import java.io.FileWriter;
import java.io.IOException;

public class Employee {
    public static void main(String[] args) throws IOException {
        File f=new File("Employee.txt");

        if(f.createNewFile()){
            System.out.println("File created");
        }else{
            System.out.println("FIle already Exsits");
        }
        
    }
}
