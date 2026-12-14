package tasks;

class marks{
    public void CalculteMarks(double tamil,double english,double maths){
        double totalMark=tamil+english+maths;
       double Avg=totalMark/3;
       CalculteMarks(Avg);
    }
    public void CalculteMarks( double Average){
         if(Average>90){
            System.out.println("Distinction");
         }
         else if(Average>60 && Average<90){
            System.out.println("Pass");
         }
         else{
            System.out.println("fail");
         }
    }
}



public class studentResult {
    public static void main(String[] args) {
        marks m=new marks();
       m. CalculteMarks(98,95,92);
    }
}
