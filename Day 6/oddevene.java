import java.util.Scanner;

public class oddevene {

    static int checker(int num){

        if ((num & 1) == 0) {

            System.out.print("The number is Even");}

        else if ((num & 0) != 0) {

            System.out.print("The Number is odd ");

        }

    return num;

        }
    public static void main(String[] args) {
        
     Scanner input = new Scanner(System.in);

     int a = input.nextInt();

     int result = checker(a);

    System.out.print("Your Number is " + result);

    }
}
    

