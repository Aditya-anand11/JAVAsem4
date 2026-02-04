public class studentobjs{
    String name;
    int rollno;

   
    public void show(){
        System.out.println(name);
        System.out.println(rollno);
    }


public static void main(String[] args){
    student s1= new student();
    s1.rollno= 1;
    s1.name= "aditya";
    s1.show();
    student s2= new student();
    s2.rollno= 2;
    s2.name= "viraj";
    s2.show();

}
}