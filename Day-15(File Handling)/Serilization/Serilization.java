import java.io.*;



class Student implements Serializable{
    int id;
    String Name;

    Student(int id,String Name){
        this.id=id;
        this.Name=Name;
    }
}
class Serilization{
    
    public static void main(String[] args) throws IOException,ClassNotFoundException  {
        Student s1=new Student(1,"Pothyes" );
        Student s2=new Student(2,"Raja" );

        FileOutputStream fos=new FileOutputStream("Student.txt");
        ObjectOutputStream oos=new ObjectOutputStream(fos);

        oos.writeObject(s1);
        oos.writeObject(s2);

        

        System.out.println("Serlization Succesfully");

        FileInputStream fis=new FileInputStream("Student.txt");
        ObjectInputStream Ois=new ObjectInputStream(fis);



        Student obj1=(Student)Ois.readObject();
        Student obj2=(Student)Ois.readObject();
        Student obj5=(Student)Ois.readObject();

        System.out.println(obj1.id);
        System.out.println(obj1.Name);
        
        System.out.println(obj5.id);
        System.out.println(obj5.Name);


        oos.close();
        fos.close();
        Ois.close();
        fis.close();  
        

    

        
    }
}