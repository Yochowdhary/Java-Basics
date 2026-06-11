// Arrays to add +10 in Even index and x2 for odd indexes 

import java.util.Arrays;

public class q8 {

    public static void main(String[] args) {
        int a[] = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100}; // Original Array
        int b[] = Arrays.copyOf(a, a.length); // Making Deep copy of array a for even indexes
        System.out.println("The even are ");
        for (int i = 0; i < a.length; i = i + 2) {
            b[i] += 10;
            System.out.print(b[i]);
        }
        int c[] = Arrays.copyOf(a, a.length); // Mkaing Deep copy of array a for storing odd index of arraya and their values
        System.out.println("The odd are ");
        for (int n = 1; n < a.length; n += 2) {
            c[n] *= 2;
            System.out.print(c[n]);
        }

    }
}
