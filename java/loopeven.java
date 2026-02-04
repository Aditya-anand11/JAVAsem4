import java.util.Scanner;
public class loopeven{

    public static void main(String[] args){
        System.out.println("enter a number");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        for(int i=2;i<=a;i=i+2){

            System.out.println(i);
        }
    }
}