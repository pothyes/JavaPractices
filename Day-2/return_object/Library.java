import java.util.Scanner;

class LibraryBook{
    String title;
    boolean isAvailble;
    public LibraryBook borrowed(){
        if(this.isAvailble==true){
            System.out.println("the book is boorowed");
            this.isAvailble=false;
        }
        else{
            System.out.println("the book is already taken");
        }

        return this;
    }
    public LibraryBook returnBook(){
        this.isAvailble=true;
        if(this.isAvailble){
            System.out.println("the book alredy return");
        }
        else{
            System.out.println("not return");
        }
        return this;
    }
}

public class Library {
    public static void main(String args[]){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a book name");
        String title;
        LibraryBook obj=new LibraryBook();
        obj.title=scan.nextLine();
       
        
        obj.borrowed();
        obj.returnBook();
        obj.borrowed();
        

    }
}
