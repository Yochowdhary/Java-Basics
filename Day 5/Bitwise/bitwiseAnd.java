import java.util.Scanner;

public class bitwiseAnd{

    public static void main(String[] args){

    Scanner input = new Scanner(System.in);

    int first = input.nextInt();
    int second = input.nextInt();

    int bitAND = first & second;

    System.out.println("Your Output is " + bitAND); 


    }
}