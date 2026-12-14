
class Batery{
    String BatteryName;
    int Mah;

    Batery(String BateryName,int Mah){
        this.BatteryName=BateryName;
        this.Mah=Mah;
    }
    void Details(){
        System.out.println("Batery name : "+BatteryName);
        System.out.println("Mah : "+Mah);
    }
}

class Mobile{
    String MobileName;
    int Prize;
    Batery b;
    

    Mobile(String MobileName,int Prize,Batery b){
        this.MobileName=MobileName;
        this.Prize=Prize;  
        this.b=b;
    }
    void Details(){
        System.out.println("Mobile Name : "+MobileName);
        System.out.println("Prize : "+Prize);
        
        b.Details();
    }
}



class MobileAndBattery{
    public static void main(String[] args) {

        
         Batery b=new Batery("Lithium", 04000);
        Mobile m=new Mobile("Vivo", 25000,b);
        m.Details();
        
    }
}