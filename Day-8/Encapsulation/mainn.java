class student{
    private int marks;

    public void setMarks(int marks){

        if(marks>0 && 100>marks){
        this.marks=marks;
        }
        else{
            System.out.println("Invalid Input");
        }
    }
   public  int getMarks(){
        return marks;
    }
}

class mainn{
    public static void main(String args[]){
        student s=new student();
        s.setMarks(88);
        System.out.println(s.getMarks());
        
    }
}
