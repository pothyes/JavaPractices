import java.util.Scanner;


class invalidIdException extends Exception{
    invalidIdException(String Message){
        super(Message);
    }
}

class invalidAgeException extends Exception{
    invalidAgeException(String Message){
        super(Message);
    }
}

class invalidBillException extends Exception{
    invalidBillException(String Message){
        super(Message);
    }
}

class DupliatePatientException extends Exception{
    DupliatePatientException(String Message){
        super(Message);
    }
}

class PatientNotFoundException extends Exception{
    PatientNotFoundException(String Message){
        super(Message);
    }
}


class Patient{
    int Id;
    String Name;
    int Age;
    String Disease;
    double Bill;

    Patient(int Id,String Name,int Age,String Disease,double  Bill){
        this.Id=Id;
        this.Name=Name;
        this.Age=Age;
        this.Disease=Disease;
        this.Bill=Bill;
    }

    public void Display(){
        System.out.println("=====Patient Report=====");
        System.out.println("Patient ID       : "+Id);
        System.out.println("PAtient Name     : "+Name );
        System.out.println("Patioent Age     : " +Age);
        System.out.println("Patient Disease  : "+Disease);
        System.out.println("Patient Bill   : "+Bill);

        System.out.println("===THANKYOU===");
    }
}



class PatientManagement{
      
      Scanner scan=new Scanner(System.in);
    Patient p[]=new Patient[100];
    int count=0;

    public void AddPatient() throws invalidIdException,invalidBillException,invalidAgeException,DupliatePatientException{
            System.out.println("====Patient Details====");
            System.out.println("Enter a Patient ID");
            int Id=scan.nextInt();
            if(Id<=0){
                throw new invalidIdException("ID must be an Atleast 1!");
            }
            for(int i=0;i<count;i++){
                if(Id==p[i].Id){
                    throw new DupliatePatientException("ID is Duplicate can Change Your ID");
                }
            }
            scan.nextLine();

            System.out.println("Enter  a Patient Name : ");
            String Name=scan.nextLine();
            
            System.out.println("Enter a Patient Age:");
            int Age=scan.nextInt();
            if(Age<0 || Age>120){
                throw new invalidAgeException("Age Must Be Valid");
            }
            scan.nextLine();
            System.out.println("Enter a Patient Disease");
            String Disease=scan.nextLine();
            System.out.println("Enter  a Patient Bill");
            double Bill=scan.nextDouble();
            if(Bill<=0 ){
                throw new invalidBillException("Bill Must Be Positive ");
            }

            p[count]=new Patient(Id, Name, Age, Disease, Bill);
            count++;

            System.out.println("Patient Details Added Succesfully");
        
    } 
    public void Display(){
            for(int i=0;i<count;i++){

        System.out.println("=====Patient Report=====");
        System.out.println("Patient ID       : "+p[i].Id);
        System.out.println("PAtient Name     : "+p[i].Name );
        System.out.println("Patioent Age     : " +p[i].Age);
        System.out.println("Patient Disease  : "+p[i].Disease);
        System.out.println("Patient Bill   : "+p[i].Bill);
            }
        
    }

    void SearchPatient(int SearchId) throws PatientNotFoundException{
        boolean found = false;
        int temp=0;
      for(int i=0;i<count;i++){
        if(p[i].Id==SearchId){
            found=true;
            temp=i;
            break;
        }
        else{
            found=false;
        }

      }

      if(found){ 
        System.out.println("====Patient Founded====");
       System.out.println("Patient ID : "+p[temp].Id);
       System.out.println("Patient Name : "+p[temp].Name);
       System.out.println("Age : "+p[temp].Age);
       System.out.println("Disease : "+p[temp].Disease);
       System.out.println("Bill : "+p[temp].Bill);
      }else{
        throw new PatientNotFoundException("Patient Not Found");
      }  
            
        }
        public void Updat(int Id) throws invalidBillException,invalidAgeException{
        boolean found = false;
        int temp=0;
      for(int i=0;i<count;i++){
        if(p[i].Id==Id){
            found=true;
            temp=i;
            break;
        }
      }
      if(found){
        scan.nextLine();
            System.out.println("Enter  a Patient Name : ");
            p[temp].Name=scan.nextLine();
            
            System.out.println("Enter a Patient Age:");
             int Age=scan.nextInt();
            if(Age<0 || Age>120){
                throw new invalidAgeException("Age Must Be Valid");
            }
            else{
                p[temp].Age=Age;
            }
            scan.nextLine();
            System.out.println("Enter a Patient Disease");
            p[temp].Disease=scan.nextLine();
            System.out.println("Enter  a Patient Bill");
            double Bill=scan.nextDouble();
            if(Bill<=0 ){
                throw new invalidBillException("Bill Must Be Positive ");
            }else{
                p[temp].Bill=Bill;
            }

            System.out.println("Patient Update  Succesfully");
        
    } 
}

    public void Delete(int Id) throws invalidIdException{
        boolean found=false;
        int temp=0;
        for(int i=0;i<count;i++){
            if(p[i].Id==Id){
                found=true;
                temp=i;
            }
        }
        if(found){
            for(int i=temp;i<count-1;i++){
            p[temp].Id=p[temp+1].Id;
            p[temp].Name=p[temp+1].Name;
            p[temp].Age=p[temp+1].Age;
            p[temp].Disease=p[temp+1].Disease;
            p[temp].Bill=p[temp+1].Bill;

            count--;
            }
            System.out.println("=====Patient Details Delete Successfully=====");
        }
        else{
            throw new invalidIdException("ID is Not found");
        }
    }

    }
public class Project {
    
        public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int n;
         PatientManagement p = new PatientManagement();

        do{
           
            System.out.println("1.Add Patient");
            System.out.println("2.Search Patient");
            System.out.println("3.Update Patient");
            System.out.println("4.Delete Patient");
            System.out.println("5.Display");
            System.out.println("6.Exit");
             System.out.println("Enter Your choice ");
            n=scan.nextInt();
            


            switch(n){
                case 1:
                    try{
                    p.AddPatient();
                    }catch(invalidIdException e){
                        System.out.println(e.getMessage());
                    }catch(invalidBillException e){
                        System.out.println(e.getMessage());
                    }catch(invalidAgeException e){
                        System.out.println(e.getMessage());
                    }catch(DupliatePatientException e){
                        System.out.println(e.getMessage());
                    }
                    break; 

                case 2:
                    System.out.println("Enter a Patient ID");
                    int search=scan.nextInt();
                    try{
                    p.SearchPatient(search);
                    }catch(PatientNotFoundException e){
                        System.out.println(e.getMessage());
                    }
                    break;
                
                case 3:
                    System.out.println("Enter a Patient ID");
                    search=scan.nextInt();
                    try{
                    p.Updat(search);
                    }catch(invalidBillException e){
                        System.out.println(e.getMessage());
                    }catch(invalidAgeException e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 4:
                    System.out.println("Enter a Id");
                    search=scan.nextInt();
                    try{
                      p.Delete(search);
                    }catch(invalidIdException e){
                        System.out.println(e.getMessage());
                    }
                    break;

                case 5:
                    p.Display();
                    break;
                case 6:
                    System.out.println("Exit Succesfully");
                    break;
            }

            
            

        }while(n!=6);
        
    }
}
