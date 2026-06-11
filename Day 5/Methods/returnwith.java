import java.util.Scanner;

public class returnwith{

    static int odd(int num) {
   
    Scanner input = new Scanner(System.in);
    System.out.print("Enter the Number ");

    num = input.nextInt();

    return (num); }

   public static void main(String[] args) {

    int result = odd(0);

    if (result % 2 == 0) {

        System.out.print("Even");}

    else if (result % 2 != 0 ) {

        System.out.print("Odd");
    }


    }
   }

