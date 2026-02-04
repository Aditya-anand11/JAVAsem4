import java.util.Scanner;
public class loop{

    public static void main(String[] args){
        System.out.println("enter a number");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        for(int i=1;i<=a;i++){
            System.out.println(i);
        }
    }
}