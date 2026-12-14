package Employee;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
import java.util.jar.Attributes.Name;

public class SearchEmployee {
    public static void main(String[] args) throws IOException {
        FileReader f=new FileReader("Employee.txt");
        BufferedReader fb=new BufferedReader(f);
        Scanner scan=new Scanner(System.in);
        String Search=scan.nextLine();
        boolean found=false;
        String word;
        
        while((word=fb.readLine())!=null){
            if(word.endsWith(Search)){
                String Name=fb.readLine();
                String Department=fb.readLine();
                System.out.println("FOunded ");
                System.out.println("DETAILS");
                System.out.println(word);
                System.out.println(Name);
                System.out.println(Department);
               found=true;
               break;
            } 
            
            }
            if(found==false){
                    System.out.println("Not found");
                    
        }
        
    }
}
