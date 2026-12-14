import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

class Employee{
    private int id;
    private String Name;
    private int Age;
    private double Salary;
    private String DepartMent;


    Employee (int id,String Name,int Age,double Salary,String DepartMent){
        this.id=id;
        this.Name=Name;
        this.Age=Age;
        this.Salary=Salary;
        this.DepartMent=DepartMent;
    
    }
    
    void fileWrite()throws IOException{
        FileWriter fw=new FileWriter("Employee.txt",true);
        fw.write("ID          :"+id+"\n");
        fw.write("Name        :"+Name+"\n");
        fw.write("Age         :"+Age+"\n");
        fw.write("Salary      :"+(int) Salary+"\n");
        fw.write("Department  :"+DepartMent+"\n");

        fw.close();
        
    }
}

    class EmployeeManageMent{
        Scanner scan=new Scanner(System.in);
        Employee emp;
       
        public void AddEmployee ()throws IOException{
             System.out.println("Enter  a ID");
             int id=scan.nextInt();
             scan.nextLine();
             
             System.out.println("Enter a Name");
             String name=scan.nextLine();
           
             System.out.println("Enter A Age ");
             int Age =scan.nextInt();
             
             System.out.println("Enter a Salary ");
             double Salary=scan.nextDouble();

             scan.nextLine();
             System.out.println("Enter a DEpartment");
             String DepartMent=scan.nextLine();
             
             emp=new Employee(id, name, Age, Salary, DepartMent);
             emp.fileWrite();
        }
        public void DisplayEmployees()throws IOException{
             BufferedReader Br=new BufferedReader(new FileReader("Employee.txt"));

        String Line=Br.readLine();
            
        while(Line!= null){
            System.out.println(Line);
            Line=Br.readLine();
        }
        Br.close();
        }

        public void SearchEmployee(String Id)throws IOException{
            BufferedReader Br=new BufferedReader(new FileReader("Employee.txt"));

            String Line;
            boolean found=false;
            String id,Name = null,Age = null,Salary = null,DepartMent = null;
            while((Line=Br.readLine())!=null){
                if(Line.endsWith(Id)){
                    found=true;
                 Id=Br.readLine();
                 Name=Br.readLine();
                 Age=Br.readLine();
                 Salary=Br.readLine();
                 DepartMent=Br.readLine();
                 System.out.println(Id);
                 System.out.println(Name);
                 System.out.println(Age);
                 System.out.println(Salary);
                 System.out.println(DepartMent);
                    break;
                }
            }
            if(!found){
            
                System.out.println("Not found");
            }
            Br.close();
        }
    }
class EmployeeMain{
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        EmployeeManageMent e=new EmployeeManageMent();
        int n;
        do{
         System.out.println("Enter a  Option");
         System.out.println("1.Add");
         System.out.println("2.Display");
         System.out.println("3.Search");
         System.out.println("10.Exit");

         n=scan.nextInt();

        switch(n){
            case 1:
                try{
                e.AddEmployee();
                }catch(IOException error){
                    System.out.println(error.getMessage());
                }
                break;
            case 2:
                try{
                    e.DisplayEmployees();
                }catch(IOException error){
                    System.out.println(error.getMessage());
                    break;
                }
            case 3:
                try{
                    System.out.println("Enter a ID");
                    String id=scan.nextLine();
                    scan.nextLine();
                    e.SearchEmployee(id);
                }catch(IOException error){
                    System.out.println(error.getMessage());
                }
                break;


                

        }
        }while(10!=n);
    }
}