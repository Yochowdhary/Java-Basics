import java.util.Scanner;

public class fourdigit{

    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        int x = input.nextInt();

        if (x<10){
            System.out.print("Its and 1 Digit Number ");

        }
        else if (x >= 10 && x<100){
            System.out.print("Its an 2 Digit Number ");

        }

        else if (x>=100 && x<1000){
            System.out.print("Its an 3 Digit Number ");
        
        }

        else if (x>=1000 && x<10000){
            System.out.print("Its an 4 Digit Number ");
        }
    }
}