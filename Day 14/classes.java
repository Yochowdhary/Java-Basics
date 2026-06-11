
import java.util.Scanner;

public class classes {

    public static class torun {

        String name = "Yogesh";
        int roll;

        torun(int roll) {
            this.roll = roll; // Here the roll number name is same variable that can be used commonly.... but the this keyword means that the class name roll means that;;
        }

        void printkr(){
            System.out.print(this.name);
        }

    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        torun TORUN = new torun(input.nextInt());
        System.out.print(TORUN.roll);
        TORUN.printkr();

    }

}
