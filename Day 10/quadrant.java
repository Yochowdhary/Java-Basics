import java.util.Scanner;

public class quadrant {

    public static void main(String[] args){

        int x, y;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the X value ");

        x = input.nextInt();

        System.out.print("Entert the Y value ");

        y = input.nextInt();


        if (x>0 && y>0){

            System.out.print("1st Quadrant");

        }
        else if ( x < 0 && y < 0){
            System.out.print("3rd Quadrant ");

        }

        else if (x >0 && y<0){
            System.out.print("4th Quadrant ");

        }

        else if (x < 0 && y >0){
            System.out.print("2nd Quadrant ");
        }


    }
}