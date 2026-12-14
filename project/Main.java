import java.util.Scanner;

abstract class Doctor{
    String DoctorName;
    String Specilization;
    double fee;

    abstract boolean CheckAvailblity(int day);
     Doctor(  String DoctorName,String Specilization,double fee){
          this.DoctorName=DoctorName;
          this.Specilization=Specilization;
          this.fee=fee;

        System.out.println("Doctor Name : "+DoctorName);
        System.out.println("Specilization : "+Specilization);
        System.out.println("Fee : "+fee);
    }
}
    interface AppointmentRulels{
        boolean CheckPatientID(String ID);
        boolean CheckAppointment(int bookedCount);
        boolean CheckPayment(double amountPaid);
    }
    class GeneralPhycion extends Doctor implements AppointmentRulels{
        GeneralPhycion(String DoctorName,String Specilization,double fee){
            super(DoctorName, Specilization, fee);
        }

    public boolean CheckPatientID(String ID){
        
        if(ID==null){
            System.out.println("You must need Patient Id");
            return false;
        }
        else{
            return true;
        }
    }
    public boolean CheckAppointment(int bookedCount){
        if(bookedCount<=3){
            System.out.println("patoent only a 2 Appontment");
            return false;
        }
        else{
            return true;
        }
    }
    public boolean CheckPayment(double amountPaid){
        if(amountPaid<fee){
            System.out.println("You need Money");
            return false;
        }
        else{
            return true;
        }
    }
    public  boolean CheckAvailblity(int day){
        if(day<=7){
            return true;
        }
        else{
            return false;
        }
    }
}

    class specialist extends Doctor implements AppointmentRulels{
         specialist(String DoctorName,String Specilization,double fee){
            super(DoctorName, Specilization, fee);
        }
public boolean CheckPatientID(String ID){
        
        if(ID==null){
            System.out.println("You must need Patient Id");
            return false;
        }
        else{
            return true;
        }
    }
    public boolean CheckAppointment(int bookedCount){
        if(bookedCount<=3){
            System.out.println("patoent only a 2 Appontment");
            return false;
        }
        else{
            return true;
        }
    }
    public boolean CheckPayment(double amountPaid){
        if(amountPaid<fee){
            System.out.println("You need Money");
            return false;
        }
        else{
            return true;
        }
    }
    public  boolean CheckAvailblity(int day){
        if(day%2==1){
            return true;
        }
        else{
            return false;
        }
    }
}
    



public class Main {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        String Name;
        String ID;
        int DoctorFee=1000;
        System.out.println("You choose 1.Genral physician    2.Specialist Doctor");
        int n=scan.nextInt();
        if(n==1){
            System.out.println("Enter a DOctor Name :");
            Name=scan.nextLine();
            System.out.println("Enter a your Payment paid");
            int paid=scan.nextInt();
           System.out.println("Enter a patient ID");
            ID=scan.nextLine();

            

            

        }
        
    }
}
