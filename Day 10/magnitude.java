import java.util.Scanner;

public class magnitude {

    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        int x = input.nextInt();

        if (x<0){
            x *= -1; }

        if (x < 69){
            System.out.print("Magnitude is Smaller than 69");

        }
        else {
        System.out.print("Magnitude is not smaller than 69 ");}
        

    }
}