import java.util.Scanner;

public class checkbitwise {
    public static void main(String[]args){

      Scanner input = new Scanner(System.in);

      System.out.print("Enter the Your Number ");

      int Number = input.nextInt();

      if ((Number & 1) == 0 ) {

        System.out.print("Even");
      } 

      else {

        System.out.print("Odd");
      }
        




    }
}