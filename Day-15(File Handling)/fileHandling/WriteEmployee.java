import java.io.FileWriter;
import java.io.IOException;

public class WriteEmployee {
    public static void main(String[] args) throws IOException {
        FileWriter fw=new FileWriter("/home/intellect/Pictures/Day-15(File Handling)/files/Employee.txt",true);
        fw.write("ID         : 02 \n");
        fw.write("Name       : Raja \n");
        fw.write("Salary     : 1500 \n" );
        fw.write("Department : CSE \n");
        fw.write("ID         : 03 \n");
        fw.write("Name       : Arun \n");
        fw.write("Salary     : 7500\n" );
        fw.write("Department : MBA \n");

        fw.close();
        System.out.println("Employee Data Added Succesfully");

        
    }
}
