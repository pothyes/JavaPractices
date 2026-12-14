package Employee;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Problems {
    public static void main(String[] args) throws IOException {
        FileReader fr=new FileReader("Employee.txt");

        int i,count = 0;
        while((i=fr.read())!=-1){
            count++;
        }
        System.out.println("count : "+count);
        
       
        fr.close();
        FileReader f1=new FileReader("Employee.txt");
         BufferedReader b=new BufferedReader(f1);
        String line;
        int LineCount = 0;
        while((line=b.readLine())!=null){
          LineCount++;
        }
        System.out.println("Lines : "+LineCount);
        
    }
}
