import java.util.Scanner;

public class problem31{

    static int sumofints(int num){

        int sum = 0;
          while(num > 0){
            sum += num % 10;
            num /= 10;
          }
        return sum;

    }

    public static void main(String args[]){

        System.out.print("Enter the Number ");

        Scanner input = new Scanner(System.in);

            int a = input.nextInt();
            
            int sum = sumofints(a);


        System.out.print("The sum is " + sum);
    }

}