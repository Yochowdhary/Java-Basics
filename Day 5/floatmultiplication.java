import java.util.Scanner;

public class floatmultiplication{

    public static void main(String[] args ){

     Scanner input = new Scanner(System.in);
     
     System.out.print("Enter the fist number ");
    
     double firstNumber = input.nextDouble();

     System.out.print("Enter the Second number ");

     double secondNumber = input.nextDouble();

     double multi = firstNumber * secondNumber;

     System.out.println("Your Multiplication Answer is " + multi);
     

    }
}