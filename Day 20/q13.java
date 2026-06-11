// Reverse printing the Array but acctually not changing the Array

public class q13{
    public static void main(String[] args) {

        int[] array = {13,293,829,7292,37379,73};
          for (int ele : array){
            System.out.print(ele+ " "); // Printed the original array using For Each loop
        }
        
        System.out.println(" "); // Printing the next line

        for (int i = ((array.length)-1);i>=0; i--){ // Run from last index till index is 0 and minus every time
            System.out.print(array[i] + " ");
        }
    }
}