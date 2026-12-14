import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.TreeSet;

class student implements Comparable<student>{
    int id;
    String Name;

    student(int id,String Name){
        this.id=id;
        this.Name=Name;
    }

    @Override
    public String toString() {
        return id+"  "+Name;
    }
    public int compareTo(student s){
        return this.id-s.id;
    }
}
public class StudentManage{
    public static void main(String[] args) {
        LinkedHashSet<student> std=new LinkedHashSet<>();
        std.add(new student(101,"Pothyes"));
        std.add(new student(101,"Pothyes"));
        std.add(new student(101,"Pothyes"));

        System.out.println(std);
    }
}