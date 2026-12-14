import java.util.HashSet;

class Student{
    int Id;
    String Name;

    Student(int Id,String Name){
        this.Id=Id;
        this.Name=Name;
    }

    @Override
    public boolean equals(Object obj) {

        if(this==obj){
            return true;
        }

        Student s=(Student) obj;

        return this.Id==s.Id&&
                this.Name.equals(s.Name);
    }

    @Override
    public int hashCode() {
        return Id+Name.hashCode();
    }

    public String toString(){
        return "Name : "+Name+
                "Id : "+Id;
    }
}

public class HashSetsDemo {
    public static void main(String[] args) {
        HashSet<Student> hs=new HashSet<>();
        hs.add(new Student(101,"Pothyes"));
        hs.add(new Student(102,"Rajan"));
        hs.add(new Student(101,"Pothyes"));

        System.out.println(hs);

    }
}

