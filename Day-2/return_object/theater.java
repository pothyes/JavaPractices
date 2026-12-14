import java.util.Scanner;

class movie_ticket{
    String movie_name;
    String seat_type;
    double movie_prize;
}

public class theater {
    public static void main(String args[]){
        movie_ticket obj_main=book_ticket();
        System.out.println("the movie name is :"+obj_main.movie_name);
        System.out.println("The total ticket prize is :"+obj_main.movie_prize);

    }
    public static movie_ticket book_ticket(){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a movie name");
        String name=scan.nextLine();
        System.out.println("Enter your seat type 1.normal 2.vip");
        String seat_type=scan.nextLine();

        double prize=0;
        switch (seat_type) {
            case "normal":
                prize=150;
                break;
            case "vip":
                prize=350;
                break;
            default:
                System.out.println("Enter a correct optrion");
                break;
        }
        movie_ticket obj=new movie_ticket();
        obj.movie_name=name;
        obj.seat_type=seat_type;
        obj.movie_prize=prize;

        return obj ;
    }
}
