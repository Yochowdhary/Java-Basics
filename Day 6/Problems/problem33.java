import java.util.Scanner;

public class problem33 {

    static int hcf(int frstNum, int secNum) {

        int storage = 1;

        int min = Math.min(frstNum, secNum);

        for (int i = 1; i <= min; i++) {

            if (frstNum % i == 0 && secNum % i == 0) {
                storage = i;   // latest common divisor store karo
            }
        }

        return storage;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the First Number ");
        int a = input.nextInt();

        System.out.print("Enter the Second Number ");
        int b = input.nextInt();

        int result = hcf(a, b);
        System.out.println("The HCF is " + result);
    }
}
