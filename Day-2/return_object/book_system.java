class book{
    String name="java";
    int prize=399;
}


public class book_system {
    public static void main(String[] args) {
        book myBook=re_book();
        System.out.println(myBook.name);
        System.out.println(myBook.prize);
        
    }
    public static book re_book(){
        book objBook=new book();
        return objBook;
    }
}
