import java.util.Scanner;

public class q1{
    static int n;
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        n = input.nextInt();
        print(1);
    }

public static void print(int x){
    if(n >= x) {
       System.out.println(x);
       print(++x);
    }
    else {
        return;
    }
  }
}