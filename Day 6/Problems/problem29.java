import java.util.Scanner;

public class problem29{

    static int numberTill(int numbr){

        int sum = 0;

        for (int i = 0; i<=numbr; i++){

            if (i % 2 != 0){

                sum += i;

            }
        
        }

        System.out.print(sum);

        return numbr;
    }

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number till you want ");

        int a = input.nextInt();

        numberTill(a);

    }
}
