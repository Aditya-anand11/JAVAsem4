import java.util.Scanner;

public class GCD_LCM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        int smaller;

        // use if-else to find smaller number
        if (a < b) {
            smaller = a;
        } else {
            smaller = b;
        }

        int gcd = 1;

        for (int i = 1; i <= smaller; i++) {
            if (a % i == 0 && b % i == 0) {
                System.out.println("Common divisor: " + i);
                gcd = i; 
            }
        }

        int lcm = (a * b) / gcd;

        System.out.println("GCD is: " + gcd);
        System.out.println("LCM is: " + lcm);
    }
}