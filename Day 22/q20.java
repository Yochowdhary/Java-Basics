// Roating of an array by 1 place (Striver)

public class q20 {

    public static void main(String args[]) {
        int[] arr = {1, 3, 5, 2, 6, 2, 7};
        int last = (arr.length) - 1; // Storing the last index of array

        int temp = arr[0]; // Stroing the first index of Array

        for (int i = 1; i < arr.length; i++) {
            arr[i - 1] = arr[i]; // We are changing the array value of one place to its upcoming face
        }
        arr[last] = temp; // Assingning the last value as the first when all swapping done
        for (int ele : arr) { // Printed the full Array
            System.out.print(ele);
        }
    }
}
