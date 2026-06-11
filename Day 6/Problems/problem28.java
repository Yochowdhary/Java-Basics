import java.util.Scanner;

public class problem28{

    static int table(int numbr){


    int multi;

    for(int i = 0; i<11; i++) {
        
        multi = numbr*i;
        System.out.println(numbr + " X " + i + " = " + multi);

    } 

    return numbr;

    }
 
    public static void main(String[] args){


    System.out.print("Entere the number ");

    Scanner input = new Scanner(System.in);

    int x = input.nextInt();

    table(x);


    }

     
}