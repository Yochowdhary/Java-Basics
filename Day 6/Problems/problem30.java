import java.util.Scanner;

public class problem30{

    static int factorial(int numbr){

        int varia = 1;

        for(int i = 1; i < numbr; i++){
           varia *= i;
           // System.out.println(varia); // This for step-by-step Factorial Solving.
        
        }
        System.out.print("Factorial is " + varia); // For one line Answer.

        return varia;
    }

    public static void main(String[] args){

        System.out.print("Enter the Value ");

        Scanner input = new Scanner(System.in);

        int a = input.nextInt();

        factorial(a);

    }
}