public class even {
    public static void main(String[] args) {
        even obj=new even();
        obj.print_even();
    }
    public void print_even(){
        for(int i=0;i<=20;i++){
            if(i%2==0){
                System.out.println(i);
            }
        }
    }
}
