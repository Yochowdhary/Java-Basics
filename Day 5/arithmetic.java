
import java.util.Scanner;

public class arithmetic {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number ");

        int firstNumber = input.nextInt();

        System.out.print("Enter 2nd Number");

        int secondNumber = input.nextInt();

        int sum = firstNumber + secondNumber;

        System.out.println("Your Sum is " + sum);

        // Sum is done till here.
        int mult = firstNumber * secondNumber;
        System.out.println("Your Multiplication is " + mult);

        // Multiplication is done till here.
        int dev = firstNumber / secondNumber;

        System.out.println("Your Devide value is " + dev);

        // Devide is done till here.
        int mod = firstNumber % secondNumber;

        System.out.println("Your Modules value is " + mod);

        // Modulus is also done till here.
    }
}
