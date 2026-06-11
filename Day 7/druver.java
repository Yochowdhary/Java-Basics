import java.util.Scanner;

public class druver{

    public static void main(String[] args){
        car myCar = new car();

    myCar.showCurrentFuel();

    System.out.print("Enter the value to add fuel");
    
    int add;

    Scanner input = new Scanner(System.in);
    add = input.nextInt();

    if(add == 1){
        myCar.addFuel(1);
    }
}

}