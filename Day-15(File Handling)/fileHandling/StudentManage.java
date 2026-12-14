import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class StudentManage {
    public static void main(String[] args) throws IOException,FileNotFoundException {
        Scanner scan=new Scanner(System.in);
        File f=new File("/home/intellect/Pictures/Day-15(File Handling)/files/StudentManage.txt");

        if(f.createNewFile()){
            System.out.println("Creates Successfully");
        }
        else{
            System.out.println("Already Exites");
        }

        System.out.println("Enter a number of Students");
        int n=scan.nextInt();
        FileWriter fw=new FileWriter(f);
        for(int i=0;i<n;i++){
            System.out.println("Enter a ID");
            int Id=scan.nextInt();
           scan.nextLine();
            System.out.println("Enter a Name ");
            String Name=scan.nextLine();
            fw.write("ID   :   "+Id+"\n");
            fw.write("Name :  "+Name+"\n");
        }
        fw.close();

        FileReader fr=new FileReader(f);

        BufferedReader br=new BufferedReader(fr);

        String Line;
        while((Line=br.readLine())!=null){
            System.out.println(Line);
        }

        //copy
        
        FileInputStream fis=new FileInputStream(f);
        FileOutputStream fos=new FileOutputStream("/home/intellect/Pictures/Day-15(File Handling)/files/StudentManageCopy.txt");
        int i;
        while((i=fis.read())!=-1){
            fos.write(i);
        }
        System.out.println("file copied Successfully");
        fis.close();
        fos.close();
    }
    
}
