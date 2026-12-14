public class rec{
    static int rec1(int i){
        
        
        if(i<=10){
            
        System.out.println("HI");
         
       
        }else{
            return 0;
        }
      
         return rec1(i+1);
    }
    public static void main(String[] args) {
        rec1(1);

    }
}