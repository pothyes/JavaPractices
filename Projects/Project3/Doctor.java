public class Doctor extends person {
    int DoctorId;
    String Spelization;
    double Salary;

    Doctor(int DoctorId,String Spelization,double Salary){
        this.DoctorId=DoctorId;
        this.Spelization=Spelization;
        this.Salary=Salary;
    }
    void DisplayDoctor(){
        System.out.println("Doctor ID     : "+DoctorId);
        System.out.println("Specilization : "+Spelization);
        System.out.println("Salary        : "+Salary);
    }
}
