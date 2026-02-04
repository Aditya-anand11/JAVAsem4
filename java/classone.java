public class student{
    String name;
    int rollno;

    student(String name, int rollno){
        this.name = name;
        this.rollno = rollno;
    }
    void show(){
        System.out.println(name);
        System.out.println(rollno);
    }
}
public static void classone(String[] args){
    student s1= new student("aditya",590013051);
    s1.show();
}