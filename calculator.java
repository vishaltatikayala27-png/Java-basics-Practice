import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {

        // SETUP
        Scanner sc = new Scanner(System.in);

        // INPUT
        System.out.print("Enter first number: ");
        double a = sc.nextDouble();

        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        // OUTPUT
        System.out.println("Addition:       " + (a + b));
        System.out.println("Subtraction:    " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division:       " + (a / b));

        // CLOSE
        sc.close();
    }
}
