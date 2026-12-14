import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;

class UserDemo1{
    Integer Id;
    String Name;

    UserDemo1(Integer Id,String Name){
        this.Name=Name;
        this.Id=Id;
    }

    @Override
    public String toString() {
        return Name +","+Id;
    }
}

class compareName implements Comparator<UserDemo1> {
    @Override
    public int compare(UserDemo1 obj1,UserDemo1 obj2 ) {
        return obj1.Name.compareTo(obj2.Name);
    }

}
class compareId implements Comparator<UserDemo1>{
    public int compare(UserDemo1 u1,UserDemo1 u2){
        return u2.Id.compareTo(u1.Id);
    }
}

public class ComparableDemo {
    public static void main(String[] args) {
        LinkedList<UserDemo1> l =new LinkedList<>();
        l.add(new UserDemo1(67,"Raja"));
        l.add(new UserDemo1(18,"Arhun"));
        l.add(new UserDemo1(2,"Raja"));
        l.add(new UserDemo1(34,"Aakash"));
        l.add(new UserDemo1(12,"Rakhvan"));

        System.out.println("Before "+l);
        Collections.sort(l,new compareId());
        System.out.println("After : "+l);

    }
}
