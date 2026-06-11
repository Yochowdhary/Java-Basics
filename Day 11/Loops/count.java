import java.util.Scanner;

public class count{

    public static void main(String [] args){

        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        String name = "yashs";

        System.out.print(name.length());

        int i = 0;

        while(n!=0){
            n /= 10;
            i++;
        }
        System.out.print(i);
    }
}