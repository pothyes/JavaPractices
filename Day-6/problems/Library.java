package problems;

import java.util.Scanner;

interface returnable{
    double calculateFine();
    
}

abstract class book{
    String title;
    String Author;
    book(String title,String Author){
        this.title=title;
        this.Author=Author;
    }
    abstract String category();
    public void showDetails(){
        System.out.println("Author Name : "+Author);
        System.out.println("Title Name : "+title);
    }

}
class LibraryBook extends book implements  returnable{
    Scanner scan=new Scanner(System.in);
    LibraryBook(String title,String Author){
        super(title, Author);
    }
    
     @Override
    String category(){
        System.out.println("Enter a category of book ");
        String cate=scan.nextLine();
        return cate;
    }

    @Override
    public double calculateFine(){
        System.out.println("Enter a Days of Late");
        int days=scan.nextInt();
        double fine=days*3;
        return fine;
    }
}


public class Library {
   
    public static void main(String[] args) {
         Scanner scan=new Scanner(System.in);
        System.out.println("Enter a book name : ");
        String BookName=scan.nextLine();
        System.out.println("Enter a author name : ");
        String Author=scan.nextLine();


        LibraryBook l=new LibraryBook(BookName, Author);
         System.out.println("Category : "+l.category());
        l.showDetails();
       
        System.out.println("FIne Amount : "+l.calculateFine());

    }
}
