
import java.util.ArrayList;
import java.util.Collections;

class UserDemo implements Comparable<UserDemo> {
    Integer id;
    String Name;

    UserDemo(Integer id, String Name) {
        this.Name = Name;
        this.id = id;
    }
    public int compareTo(UserDemo ob) {

        return id.compareTo(ob.id);
    }



    @Override
    public String toString() {
        return Name + ","+ id;
    }
}


public class compareDemo {
    public static void main(String[] args) {
        ArrayList<UserDemo> a=new ArrayList<>();
        a.add(new UserDemo(1,"Pothyes"));
        a.add(new UserDemo(2,"Rajesh"));
        a.add(new UserDemo(8,"Rama"));

        System.out.println("before : "+a);
        Collections.sort(a);
        System.out.println("After : "+a);

    }
}
