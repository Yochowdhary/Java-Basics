
import java.util.Scanner;

public class problem32 {

    static int lcm(int firstNum, int secondNum) {

        for (int i = 1; ; i++) { // infinite loop chalna hai isliye no Conditon.

            int storage = firstNum * i;

            if (storage % secondNum == 0) {
                return storage;
            }
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Entere the First Number ");

        int a = input.nextInt();

        System.out.print("Enter the second Number ");

        int b = input.nextInt();

        lcm(a, b);

        int result = lcm(a, b);

        System.out.println("The Least Number is " + result);
    }
}
