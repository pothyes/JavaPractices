import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;


public class BufferReaderEmployee {
    public static void main(String[] args) throws IOException {
        BufferedReader b=new BufferedReader
        (new FileReader("/home/intellect/Pictures/Day-15(File Handling)/files/Employee.txt"));

    
       String s;
       int count=0;
       while((s=b.readLine())!=null){
        if(s.contains("N")&&s.contains("a")&&s.contains("m")&&s.contains("e")){
            count++;
        }
       }
       System.out.println("Total Employees : "+count);
       b.close();
            
    }
}


