// Shorting of Arrays 

import java.util.Arrays;

public class q7{
    public static void main(String[] args) {
        int a [] = {1,5,3,0,10};
        print(a); // Printing original array
        Arrays.sort(a); // Sorting array a and then again printed 
        print(a);

    }

    public static void print(int[] a){
        for(int i = 0; i<a.length; i++){
            System.out.print(a[i]);
        }

        System.out.println("");
    }
}