//Making Deep (Real copyies of array)

import java.util.Arrays;

public class q6{
    public static void main(String[] args) {
        int [] a = {20,30,40,50,60,70}; // This array name is a 
        int b[] = Arrays.copyOf(a,a.length); // This is complete different array and its name is b, which makes copy of array a
        int c[] = a; // This is Shallow copy means the same array haas two names 1. is a and the 2. is c

        b[0] = 1; // As a result this work as independent and does not effect the original array that is a
        System.out.println(a[0]);
        System.out.println(b[0]);
    }
}