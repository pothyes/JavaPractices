import java.io.File;
import java.io.IOException;


class FileCreate{
    public static void main(String[] args) throws IOException {
        File f1=new File("File.txt");

        if(f1.createNewFile()){
            System.out.println("File Created");
        }else{
            System.out.println("File Not Created");
        }
        System.out.println(f1.getName());
        System.out.println(f1.getAbsolutePath());
        System.out.println(f1.isFile());
        System.out.println(f1.length());
        System.out.println(f1.isDirectory());
    }
}