
import java.util.Scanner;

public class FactorialWhile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int n = scanner.nextInt();

        if (n >= 0) {
            int result = 1;
            int i = 1;
            while (i <= n) {
                result *= i;
                i++;
            }
            System.out.println("Factorial of " + n + " is " + result);
        } else {
            System.out.println("Enter a non-negative integer.");
        }
    }
}
