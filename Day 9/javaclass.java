import java.util.Scanner;

public class javaclass {

    int rollNUmber;
    double cgPa;

    // static method to take roll number input
    static int roll() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Roll Number: ");
        int rollnumber = input.nextInt();
        return rollnumber;
    }
}