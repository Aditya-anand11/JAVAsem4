public class student{
    String name;
    int rollno;

   
    public void show(){
        System.out.println(name);
        System.out.println(rollno);
    }


public static void main(String[] args){
    student s= new student();
    s.rollno= 1;
    s.name= "aditya";
    s.show();
}
}