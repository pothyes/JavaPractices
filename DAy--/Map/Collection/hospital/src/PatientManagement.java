import java.util.ArrayList;
import java.util.Scanner;

class Patient{
    int Id;
    String Name;
    int Age;
    String Disease;

    Patient(int Id,String Name,int Age,String Disease){
        this.Id=Id;
        this.Name=Name;
        this.Age=Age;
        this.Disease=Disease;
    }

    @Override
    public String toString() {
        return "ID : "+Id+
                " Name:"+Name +
                " Age : "+Age+
                " Disease: "+Disease;
    }
}

public class PatientManagement {

    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        ArrayList<Patient> patient=new ArrayList<>();


        System.out.println("Enter a Patient ID");
        int id=scan.nextInt();
        scan.nextLine();
        System.out.println("Enter a Name");
        String name=scan.nextLine();

        System.out.println("enter a Age");
        int Age=scan.nextInt();
        System.out.println("Enter a Disease");
        String Disease=scan.nextLine();

        Patient p=new Patient(id,name,Age,Disease);
        patient.add(p);
        System.out.println(patient);

    }
}

