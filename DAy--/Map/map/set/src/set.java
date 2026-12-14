import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;

class student{
    int id;
    String Name;
    student(int id,String Name){
        this.id=id;
        this.Name=Name;
    }

    @Override
    public String toString() {
        return id  + " \n "+Name;


    }
}

public class set {
    public static void main(String[] args) {
        LinkedHashSet<student> s=new LinkedHashSet<>();
        s.add(new student(1,"pothyes"));
        s.add(new student(1,"Tamil"));
        s.add(new student(2,"pothyes"));
        s.add(new student(1,"pothyes"));

        System.out.println(s);
    }
}
