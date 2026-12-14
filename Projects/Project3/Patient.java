public class Patient extends person {
    
    int PatientId;
    String Disease;
    String BloodGroup;
    int RoomNo;

    Patient(int PatientId,String Disease,String BloodGroup,int RoomNo){
        this.PatientId=PatientId;
        this.Disease=Disease;
        this.BloodGroup=BloodGroup;
        this.RoomNo=RoomNo;
    }
    class MedicalRecord{
        int RecordId;
        String Diagnosis;
        String Medicene;

        MedicalRecord(int RecordId,String Diagnosis,String Medicene){
            this.RecordId=RecordId;
            this.Diagnosis=Diagnosis;
            this.Medicene=Medicene;
        }
        void DisplayMedicalRecord(){
        System.out.println("====Medical Record ==== ");
        System.out.println("Record Id : "+RecordId);
        System.out.println("Diagnose  : "+Diagnosis);
        System.out.println("Medicine  : "+Medicene);
        }
    }

    void displayPatient(){
        System.out.println("Patient Id     : "+PatientId);
        System.out.println("Disease        : "+Disease);
        System.out.println("Blood Group    :"+BloodGroup);
        System.out.println("Romm No        : " +RoomNo);
             
        
            
    }
}
