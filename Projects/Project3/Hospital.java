import java.util.Scanner;

public class Hospital {
    String HospitalName="Kovai Medical";
    Patient p[];
    Doctor d[];
    Patient.MedicalRecord pm[];

    Scanner scan=new Scanner(System.in);
    
    void AddPatients(){
        
        int Patientcount=0;

        System.out.println("Enter a Patient Id");
        int id=scan.nextInt();
        scan.nextLine();
        System.out.println("Enter  a Disease Name ");
        String Disease=scan.nextLine();
        System.out.println("Enter a Blood Group ");
        String BloodGroup=scan.nextLine();
        System.out.println("Enter  a Room Number  ");
        int RoonNo=scan.nextInt();

        p[Patientcount]=new Patient(id, Disease, BloodGroup, RoonNo);
        

        

        System.out.println("====Medicine Details====");
        System.out.println("Enter a Record ID ");
        int recordId=scan.nextInt();
        System.out.println("Enter a Diagnosis ");
        String Diagnosis=scan.nextLine();
        System.out.println("Enter a Medicine ");
        String Medicene=scan.nextLine();

        pm[Patientcount]=p.new [Patientcount].MedicalRecord(recordId, Diagnosis, Medicene);
        Patientcount++;

        
    }

    void AddDoctore(){
        int Doctorcount=0;
        System.out.println("Enter a Doctor Id ");
        int id=scan.nextInt();
        scan.nextLine();
        System.out.println("Enter a Speclizatin ");
        String Specilization=scan.nextLine();
        System.out.println("Enter  a Salary ");
        double Salary=scan.nextDouble();

        d[Doctorcount]=new Doctor(id, Specilization, Salary);
        Doctorcount++;

        

    }

    void SearchPatient(){
        int Patientcountcount=0;
        System.out.println("Enter a Patient Id");
        int Id=scan.nextInt();
        int temp=0;
        for(int i=0;i<Patientcount;i++){
            if(p[i].PatientId==Id){
                System.out.println("Patient has Been Found");
                temp=i;
                break;
            }
        }
        System.out.println("===Details===");
        System.out.println("Patient Id : "+p[temp].PatientId);
        System.out.println("Disease : "+p[temp].Disease);
        System.out.println("Blood Group : "+p[temp].BloodGroup);
        System.out.println("Room No : "+p[temp].RoomNo);

        System.out.println("===Medical Record===");
        System.out.println("Record Id : "+pm[temp].recordId);
        System.out.println("Diagnosis : "+pm[temp].Diagnosis);
        System.out.println("Mediciene : "+pm[temp].Medicine);

    }

     void SearchDoctor(){
        int count=0;
        System.out.println("Enter  a Doctor  Id");
        int Id=scan.nextInt();
        int temp=0;
        for(int i=0;i<count;i++){
            if(d[i].DoctorId==Id){
                System.out.println("Doctore has Been Found");
                temp=i;
                break;
            }
        }
        System.out.println("===Details===");
        System.out.println("Doctor Id    : "+d[temp].DoctorId);
        System.out.println("Speclization : "+d[temp].Spelization);
        System.out.println("Salary       : "+d[temp].Salary);
    }

    void displayPatient(){
        int count=5;
        System.out.println("====Patient Details====");
        for(int i=0;i<count;i++){
            p[i].displayPatient();
        }
    }

    void DisplayDoctor(){
        int count =5;
        System.out.println("====Doctors=====");
        for(int i=0;i<count;i++){
            d[i].DisplayDoctor();
        }

    }

}
