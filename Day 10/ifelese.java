import java.util.Scanner;

public class ifelese{

    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        double x;
        int n;

        x = input.nextDouble();
        n = (int)x;

        if(x == n){
            System.out.print("Its an Intiger");
        }
        else {
            System.out.print("Not Integer");
        }
    }
}