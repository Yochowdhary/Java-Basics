
import java.util.Scanner;


public class practise {

    static int loop(int numberOf) {

        int count = 0;

        while (numberOf > count) {
            
            System.out.println("1");
            count ++;
        }
        return numberOf;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of times to print ");

        int a = input.nextInt();

        loop(a);

    }

}
