class employee{
    void work(){
        System.out.println("Employee is working");
    }
}
class manager extends employee{
    void meeting(){
        System.out.println("meeting time 1 o clock");
    }
}

public class Employeemanager {
    public static void main(String[] args) {
        manager m=new manager();
        m.work();m.meeting(); 
    }
}
