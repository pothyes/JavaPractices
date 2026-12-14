class students{
    String name="Pothyes";
    int mark=100;
}

public class student {
    public static void main(String[] args) {
        students mystd=retur_obj();
        System.out.println(mystd.name);
        System.out.println(mystd.mark);
    }
    public static students retur_obj(){
        students objstudents=new students();
        return objstudents;
    }
}
