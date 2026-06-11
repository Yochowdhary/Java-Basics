import java.util.Scanner;
public class rectangleperimete {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the Length of Rectangle ");

        int x = input.nextInt();

        System.out.print("Enter the Breath of Rectangle ");

        int y = input.nextInt();

        System.out.print("The perimeter of the rectangle is " + (x*y));


    }

}
