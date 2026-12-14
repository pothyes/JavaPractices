import java.util.ArrayList;

class student{
    int id;
    String Name;
    int age;

    student(int id,String Name,int age){
        this.id=id;
        this.Name=Name;
        this.age=age;
    }

    @Override
    public String toString() {
        return "Name : "+Name+
                " Id : "+ id+
                " Age : "+age +" \n";
    }
}

public class StudentManage {
    public static void main(String[] args) {
        ArrayList<student> a=new ArrayList<>();
        a.add(new student(101,"Pothyes",19));
        a.add(new student(102,"Aakash",23));
        a.add(new student(100,"Ramu",19));


        a.sort((s1,s2)->s1.id- s2.id);
        System.out.println(a);
        a.sort((s1,s2)->s1.Name.length()-s2.Name.length());
        System.out.println(a);
        a.sort((s1,s2)->s2.age-s1.age);
        System.out.println(a);

        a.sort((s1,s2)->{
            if(s1.age==s2.age){
                return s1.age-s2.age;
            }
            return s1.Name.compareTo(s2.Name);
        });
        System.out.println(a);
    }
}
