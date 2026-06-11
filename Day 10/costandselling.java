import java.util.Scanner;

public class costandselling{

    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        int x; // Cost price
        int y; // Selling price
        int margine;

        System.out.print("Enter the costing Price ");
        
        x = input.nextInt();

        System.out.print("Enter the selling price ");

        y = input.nextInt();

        if (y>x){

            margine = y-x;
            System.out.print("It is in profit " + margine);
        }

        else if (x>y) {
            margine = ((y-x)* -1);
            System.out.print("It is Loss " + margine);
        }
        else {
            System.out.print("No profit and No loss");
        }
        }
    }