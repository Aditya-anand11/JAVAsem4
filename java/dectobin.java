import java.util.Scanner;
public class dectobin{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int arr[]=new int[100];
        int i=0;
        while(a>0){
            arr[i]=a%2;
            a=a/2;
            i++;

        }
           for(int j=i-1;j>=0;j--){
        System.out.print(arr[j]);
    }
    }
 
}