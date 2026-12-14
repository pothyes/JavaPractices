package Inheitence.Multilevel_inheritence;

class school{
    void rules(){
        System.out.println("All the students must wear shoes");
    }
}
class college extends school{
    void course(){
        System.out.println("colloges have multiple cources");
    }
}
class univercity extends college{
    void degree(){
        System.out.println("Univercities are only gives degree");
    }
}



public class EducationSystem {
   public static void main(String[] args) {
    univercity u=new univercity();
    u.rules();u.course();u.degree();
   } 
}
