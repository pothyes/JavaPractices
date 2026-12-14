import java.io.File;
import java.io.IOException;

public class Create {
    public static void main(String[] args) throws IOException {
        File f1=new File("/home/intellect/Pictures/Day-15(File Handling)/files/Employee.txt");

        if(f1.createNewFile()){
            System.out.println("File created");
        }
        else{
            System.out.println("FIle not created");
        }

        System.out.println("=====File Details====");
        System.out.println(f1.getName());
        System.out.println(f1.length());
        System.out.println(f1.getAbsolutePath());
        System.out.println(f1.exists());
    }
}
