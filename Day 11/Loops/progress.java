import java.util.Scanner;

public class progress{

    public static void main(String[] args){

        System.out.print("Enter the value of N ");
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        int i = 0;

        while (i<n)

            System.out.println(i);
            n -= i;
            System.out.println(n);
        }

    }