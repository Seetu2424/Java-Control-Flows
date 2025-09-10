
import java.util.Scanner;

public class SumNaturalWhile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a natural number: ");
        int n = scanner.nextInt();

        if (n >= 1) {
            int i = 1, sum = 0;
            while (i <= n) {
                sum += i;
                i++;
            }

            int formulaSum = n * (n + 1) / 2;
            System.out.println("Sum using while loop: " + sum);
            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Results match? " + (sum == formulaSum));
        } else {
            System.out.println("Not a natural number.");
        }
    }
}
