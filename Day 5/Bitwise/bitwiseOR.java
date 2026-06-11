import java.util.Scanner;

public class bitwiseOR {


    public static void main(String[]args){

    Scanner input = new Scanner(System.in);

    int firstNumber = input.nextInt();
    int secondNumber = input.nextInt();

    int after = firstNumber | secondNumber ;
    
    System.out.print(after);

    }
}