import java.util.Scanner;

public class ternaryinput{

    public static int condition(int x){
        Scanner input = new Scanner(System.in);

        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();

        int value = ((a > b) ? (c > b ? b : c) : (a > c) ? c : a);

        return(value);
    }

    public static void main(String [] args){
        int result = condition(0);

        System.out.print(result);
    }
}               