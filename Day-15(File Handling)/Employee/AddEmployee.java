package Employee;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class AddEmployee {
    public static void main(String[] args) throws IOException {
        FileWriter fw=new FileWriter("Employee.txt");

        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a Number of Employees");
        int n=scan.nextInt();
        int id;
        String Name;
        String Department;

        for(int i=0;i<n;i++){
            System.out.println("Enter a ID :");
            id=scan.nextInt();
            fw.write("ID          : "+id+"\n");
            scan.nextLine();
            System.out.println("Enter a Name : ");
            Name=scan.nextLine();
            fw.write("Name        : "+Name+"\n");
            System.out.println("Enter a Department ");
            Department=scan.nextLine();
            fw.write("Department  : "+Department+"\n");
        }
        System.out.println();
        fw.close();
        
    }
}
