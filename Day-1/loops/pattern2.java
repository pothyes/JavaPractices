package loops;

public class pattern2 {
    public static void main(String[] args) {

        for(int i=0;i<=5;i++){
            for(int j=0;j<i;j++){
                System.out.print("* "); 
            }   
            for(int k=0;k<5;k++){
                System.out.print("l ");
                System.out.println();
            }
            
        }
            
            System.out.println();
        

        for(int i=0;i<5;i++){
            for(int j=i;j<5;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
