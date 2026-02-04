import java.util.Scanner;
public class userdata{
    String name;
    int age;

public void setuser(String name, int age){
    this.name= name;
    this.age= age;
}
    
    public void show(){
        System.out.println(name);
        System.out.println(age);
    }


public static void main(String[] args){
    userdata s= new userdata();
    int age;
    String name;
    Scanner sc= new Scanner(System.in);
    System.out.println("enter name");
    name= sc.nextLine();
    System.out.println("enter age");    
    age= sc.nextInt();
    s.setuser(name, age);
    s.show();

}
}