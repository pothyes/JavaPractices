import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Scanner;
import java.util.TreeMap;

class EmployeeSystem{
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        HashMap<Integer,String> employee=new HashMap<Integer, String>();
        LinkedHashMap<Integer,String> maintainEmployee=new LinkedHashMap<>();
        TreeMap<Integer,String> displayEmployee=new TreeMap<>();

        int choose;
        int Id = 0;
        String Name=null;

        do{
            System.out.println("1.Add Employee");
            System.out.println("2.Remove Employee");
            System.out.println("3.Search Employee");
            System.out.println("4.Display Employee");
            System.out.println("5.Update Employee");
            System.out.println("6.Exit");

            System.out.println("Enter a Option");
            choose=scan.nextInt();

            switch (choose){
                case 1:
                    System.out.println("Enter a Employee ID");
                    Id = scan.nextInt();
                    if(!employee.containsKey(Id)) {

                    scan.nextLine();
                    System.out.println("Enter a Employee Name");
                    Name = scan.nextLine();

                        employee.put(Id,Name);
                        maintainEmployee.put(Id,Name);
                        displayEmployee.put(Id,Name);

                        System.out.println("Employee Details Added Suceesfully");
                }else {
                    System.out.println("Id Has Been Exits");
                }

                break;
                case 2:
                    System.out.println("Enter a Id");
                    Id=scan.nextInt();
                    if(employee.containsKey(Id)){
                        employee.remove(Id);
                        maintainEmployee.remove(Id);
                        displayEmployee.remove(Id);

                        System.out.println("Employee Details has been Removed ");
                    }
                    else{
                        System.out.println("Employee Id Has been Not Found");
                    }
                    break;
                case 3:
                    System.out.println("====Search Employee=====");
                    System.out.println("Enter a Employee Id ");
                    Id=scan.nextInt();

                    if(employee.containsKey(Id)) {
                        System.out.println("ID : "+Id+"-->"+employee.get(Id));
                    }else{
                        System.out.println("Employee Details Not Found");
                    }
                    break;
                case 4:
                    System.out.println("=====Employee Details=====");
                    System.out.println(displayEmployee);
                    break;
                case 5:
                    System.out.println("=======Update Employee====");
                    System.out.println("Enter a Employee ID");
                    Id=scan.nextInt();
                    scan.nextLine();

                    if(employee.containsKey(Id)){
                        System.out.println("Enter a Employee Name");
                        Name=scan.nextLine();
                        employee.put(Id,Name);
                        maintainEmployee.put(Id,Name);
                        displayEmployee.put(Id,Name);
                    }
                    break;
                case 6:
                    System.out.println("Exit Successfully");
                    break;
                default:
                    System.out.println("You choose Wrong Option");

            }


        }while (choose!=6);





    }
}