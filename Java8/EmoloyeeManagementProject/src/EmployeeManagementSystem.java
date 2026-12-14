import java.util.*;

public class EmployeeManagementSystem{
    public static void main(String[] args) {
        Map<Integer,Employee> emp=new LinkedHashMap<>();
        int choice;
        int Id=0;
        String Name;
        Integer Age;
        String Department;
        int Salary;
        Scanner scan=new Scanner(System.in);
        do {
            System.out.println("1.Add Emploee");
            System.out.println("2.Display");
            System.out.println("3.Search");
            choice=scan.nextInt();


            switch (choice){

                case 1:
                    System.out.println("Enter a ID ");
                    Id = scan.nextInt();
                    if(!emp.containsKey(Id)) {

                        scan.nextLine();
                        System.out.println("Enter a Name ");
                        Name=scan.nextLine();
                        System.out.println("Enter a Age ");
                        Age=scan.nextInt();
                        scan.nextLine();
                        System.out.println("Enter a Department");
                        Department=scan.nextLine();
                        System.out.println("Enter a salary ");
                        Salary=scan.nextInt();

                        emp.put(Id,new Employee(Name,Age,Department,Salary));
                    }
                    else{
                        System.out.println("ID Already Exits");
                    }

                    break;

                case 2:
                    System.out.println("------------Employee List-------------");

                    for(Map.Entry<Integer,Employee> entry:emp.entrySet()){
                        System.out.println(" ID :  "+entry.getKey() +"  \n"+entry.getValue());
                    }
                    break;

                case 3:
                    System.out.println("-----------Search Employees-----------");

                    System.out.println("Enter a ID");
                    Id=scan.nextInt();

                    if(emp.containsKey(Id)){
                        System.out.println("Id Has Founded ");
                        System.out.println("-----Details----");
                        System.out.println(emp.get(Id));
                    }else{
                        System.out.println("Id Has been not found");
                    }
                    break;

                case 4:
                    System.out.println("-----------Delete Employee-------------");

                    System.out.println("Enter a ID");
                    Id=scan.nextInt();

                    if(emp.containsKey(Id)){

                        emp.remove(Id);
                        System.out.println(Id +"ID deleted Successfully");
                    }else{
                        System.out.println("Id not found!");
                    }
                    break;
                case 5:
                    System.out.println("--------------------------");



            }

        }while(10!=choice);


    }
}