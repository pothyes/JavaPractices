import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Product implements Serializable{
    int Id;
    String Name;
    int Price;

    Product(int Id,String Name,int Price){
        this.Id=Id;
        this.Name=Name;
        this.Price=Price;
    }
}

public class ProductSerilization{
    public static void main(String[] args) throws IOException,ClassNotFoundException {
        Product p1=new Product(1, "Mouse", 1000);
        Product p2=new Product(2, "TV", 17000);
        Product p3=new Product(3, "AC", 25000);



        FileOutputStream fos=new FileOutputStream("Product.txt");
        ObjectOutputStream oos=new ObjectOutputStream(fos);

        oos.writeObject(p1);
        oos.writeObject(p2);
        oos.writeObject(p3);

        System.out.println("Serilization Succesfullly");


        FileInputStream fis=new FileInputStream("Product.txt");
        ObjectInputStream ois=new ObjectInputStream(fis);

        Product obj1=(Product)ois.readObject();
        Product obj2=(Product)ois.readObject();
        Product obj3=(Product)ois.readObject();

        System.out.println(" ID : "+obj1.Id +"\n Name : "+obj1.Name+"\n Price : "+obj1.Price);
        System.out.println(" ID : "+obj2.Id +"\n Name : "+obj2.Name+"\n Price : "+obj2.Price);
        System.out.println(" ID : "+obj3.Id +"\n Name : "+obj3.Name+"\n Price : "+obj3.Price);
        
        oos.close();
        fis.close();;
        ois.close();
        fos.close();
        

    }
}