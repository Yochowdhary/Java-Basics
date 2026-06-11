import java.util.Scanner;

public class withreturn{

    static int sum(int a, int b){

        Scanner input = new Scanner(System.in);

        a = input.nextInt();
        b = input.nextInt();

        return(a+b);
    }

    public static void main(String[] args){

        int result = sum(0,0);
    
    System.out.print("Sum = " + result);

    }
}