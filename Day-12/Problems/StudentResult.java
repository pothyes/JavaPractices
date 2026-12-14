import java.util.*;
public class StudentResult {
    
    public static void main(String args[]){
        System.out.println("Enter a Number of student");
        Scanner scan=new Scanner(System.in);
        int n =scan.nextInt();
        int marks[]=new int[n];
        int total=0;

        System.out.println("Enter a Marks");
        try{
        for(int i=0;i<marks.length;i++){
            marks[i]=scan.nextInt();
        }
        
        for(int i=0;i<marks.length;i++){
            
            total+=marks[i];
        }
        double average=total/n;

        int max=0;
        Arrays.sort(marks);
        
        System.out.println("Average Mark : "+average);
        System.out.println("Total Mark :"+total);
         System.out.println("Hghest Mark: "+marks[n-1]);
         System.out.println("Lowest Mark : "+marks[0]);

        
    }catch(Exception e){
        System.out.println(e);
    }
    }
}

