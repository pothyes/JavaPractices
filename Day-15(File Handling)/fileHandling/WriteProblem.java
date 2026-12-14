import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class WriteProblem {
    public static void main(String[] args) throws IOException {
        FileWriter fw=new FileWriter("/home/intellect/Pictures/Day-15(File Handling)/files/Employee.txt");
        fw.write("ID         : 01 \n");
        fw.write("Name       : Pothyes \n");
        fw.write("Salary     : 1000 \n" );
        fw.write("Department : IT \n");

        fw.close();
    }
}
