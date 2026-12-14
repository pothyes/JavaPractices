import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

class Patient {
    int Id;
    String PatientName;
    int Age;
    String Disease;
    boolean isEmergency;

    Patient(int Id, String PatientName, int Age, String Disease, boolean isEmergency) {
        this.Id = Id;
        this.PatientName = PatientName;
        this.Age = Age;
        this.Disease = Disease;
        this.isEmergency=isEmergency;
    }

    public String toString() {
        return "Id: "+ Id +
                "Patient Name : " + PatientName +
                "Age :  " + Age +
                " Disease : " + Disease;
    }
}
public class HospitalManagementSystem {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);

        HashSet<Integer> PatientId=new HashSet<>();

        LinkedHashSet<Integer> maintainOrder=new LinkedHashSet<>();

        TreeSet<Integer>SortedPatientId=new TreeSet<>();

        HashMap<Integer,Patient> PatientDetails=new HashMap<>();

        LinkedHashMap<Integer,Patient>MaintainPatientDetails=new LinkedHashMap<>();

        TreeMap<Integer,Patient> SortedPatientDetails=new TreeMap<>();

        Hashtable<Integer,Patient> Emergency=new Hashtable<>();

        ConcurrentHashMap<Integer,Patient> foundPatient=new ConcurrentHashMap<>();

        int choose;
        do{
            System.out.println("1.Add Patient");
            System.out.println("2.Maintain Order");
            System.out.println("3.Sorted ID");
            System.out.println("4.PatientDetail");
            System.out.println("5.Maintain Order Patient Detail");
            System.out.println("6.Sorted Patient Detals");
            System.out.println("7.Emergency");
            System.out.println("8.Search");
            System.out.println("9.Exit");

            System.out.print("Choose : ");
            choose=scan.nextInt();
            String Name,Disease;
            int Id,Age;
            switch (choose){
                case 1:
                    System.out.print("Enter a Patient ID ");
                    Id=scan.nextInt();
                    if(!MaintainPatientDetails.containsKey(Id)){
                        System.out.print("Entrer a Patient name : ");
                        scan.nextLine();
                        Name=scan.nextLine();
                        System.out.print("Enter a Age : ");
                        Age=scan.nextInt();
                        scan.nextLine();
                        System.out.print("Enter a Disease : ");
                        Disease=scan.nextLine();
                        System.out.println("Patient is Emergency Yes/No");
                        String isEmergency=scan.nextLine();
                         boolean emergency=false;
                        if(isEmergency.equalsIgnoreCase("Yes")){
                            emergency=true;
                            System.out.println("Patient is Emergency!");
                        }

                        Patient p=new Patient(Id,Name,Age,Disease,emergency);

                        PatientId.add(Id);
                        maintainOrder.add(Id);
                        SortedPatientId.add(Id);
                        PatientDetails.put(Id,p);
                        MaintainPatientDetails.put(Id,p);
                        SortedPatientDetails.put(Id,p);
                        if(emergency){
                            Emergency.put(Id,p);
                        }
                        foundPatient.putIfAbsent(Id,p);
                    }else{
                        System.out.println("Patient Id Already Exits");
                    }
                    break;
                case 2:
                    System.out.println("Maint order ID : "+maintainOrder);
                    break;
                case 3:
                    System.out.println("Sorted ID : "+SortedPatientId);
                    break;
                case 4:
                    System.out.println("Pataint Details : "+PatientDetails);
                    break;
                case 5:
                    System.out.println("Maintail Patient Details: "+ MaintainPatientDetails);
                    break;
                case 6:
                    System.out.println("Sorted Patient Details : "+SortedPatientDetails);
                    break;
                case 7:
                    for (Map.Entry<Integer, Patient> entry :
                            Emergency.entrySet()){
                        Patient p=entry.getValue();
                        if(p.isEmergency){
                            System.out.println("Emegency Patient : "+p);
                        }
                    }
                    break;
                case 8:
                    System.out.println("Enter a Patient Id to Search:");
                    int Patientid=scan.nextInt();
                    Patient search=foundPatient.get(Patientid);
                    if(search!=null){
                    System.out.println("Id has been  found");
                        System.out.println(search);
                }else{
                    System.out.println("Id not found");
                }
                break;
                case 9:
                    System.out.println("Exit Successfully");
                    break;
                default:
                    System.out.println("You choose wrong Option");
            }

        }while(choose!=9);

    }
}
