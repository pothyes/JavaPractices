import java.util.Scanner;

class HospitalManagement{
    public static void main(String args[]){
        Scanner scan=new Scanner(System.in);
        Hospital h=new Hospital();
        System.out.println("Enter  your choose");
        int choose=0;

        do {
           
            System.out.println("1.Add Patient");
            System.out.println("2.Add Doctors");
            System.out.println("3.Search Patient");
            System.out.println("4.Search Doctor");
            System.out.println("5.Display Patient");
            System.out.println("6.Display Doctor");
            System.out.println("7.Exit");
             choose=scan.nextInt();

             switch(choose){
                case 1:
                    h.AddPatients();
                    break;
                case 2:
                    h.AddDoctore();
                    break;
                case 3:
                    h.SearchPatient();
                    break;
                case 4:
                    h.SearchDoctor();
                    break;
                case 5:
                    h.displayPatient();
                    break;
                case 6:
                    h.DisplayDoctor();
                    break;
                case 7:
                    System.out.println("Thank you");
                    break;
                default:
                    System.out.println("You choose Wrong Option");
             }
            
        }while(7!=choose);
    }
}