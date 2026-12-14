import java.io.FileReader;
import java.io.IOException;


public class ReadEmployee {
    public static void main(String[] args) throws IOException {

        FileReader fr=new FileReader("/home/intellect/Pictures/Day-15(File Handling)/files/Employee.txt");
        int i;
        while((i=fr.read())!=-1){
            System.out.print((char)i);
            
        }
        System.out.println();
        fr.close();
    }
    
}
