import java.io.FileWriter;
import java.io.IOException;

public class WriteData {
    public static void main(String[] args) throws IOException {
        FileWriter fw=new FileWriter("/home/intellect/Pictures/Day-15(File Handling)/files/File.txt");
        fw.write("ID     :  01 \n");
        fw.write("Name   : Pothyes \n");
        fw.write("Salary : 10000");

        fw.close();
        System.out.println("Succesfully Read");
    }
}
