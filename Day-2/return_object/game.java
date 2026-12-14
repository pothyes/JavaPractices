import java.util.Scanner;

class player{
    String name;
    int score;
}
public class game {
    public static void main(String[] args) {
        player objinfo=get_player_info();

        System.out.println("player name is: "+objinfo.name);
        System.out.println(objinfo.name+" score is: "+objinfo.score);
        
    }
    public static player get_player_info(){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a player name");
        String name=scan.nextLine();
        System.out.println("Enter a player score");
        int score=scan.nextInt();

        player objplayer=new player();
        objplayer.name=name;
        objplayer.score=score;


        return objplayer;

    }
}
