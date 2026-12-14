class student{
    int marks;

    public student ubdate_mark(int new_mark){
        this.marks=new_mark;
        
        return this;
    }
}
public class college {
    public static void main(String args[]){
        
        student objmain=new student();
        student a =objmain.ubdate_mark(90);
        System.out.println(a.marks);
        

    }
}
