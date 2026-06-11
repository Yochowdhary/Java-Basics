// Making and using Shallow copy of Arrays

public class q5{
    public static void main(String[] args) {
        int[] array = {1,3,5,7,9};
        int [] y = array; // y became the shallow copy of array, and we can use the same array form name array and y
        chnage(y);
        System.out.println(array[1]);
    }

    public static void chnage(int[] o){ // The array passed here was y and then in this function we call this array as o
        o[1] = 100;
    }
}