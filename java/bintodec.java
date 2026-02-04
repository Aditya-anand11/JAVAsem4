import java.util.Scanner;

class bintodec {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter binary number: ");
        int bin = sc.nextInt();

        int dec = 0;
        int pow = 1;  
        while (bin > 0) {
            int digit = bin % 10;
            dec = dec + digit * pow;
            pow = pow * 2;
            bin = bin / 10;
        }

        System.out.println(dec);
    }
}
