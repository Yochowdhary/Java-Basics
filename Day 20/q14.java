// Reversing of an Aarray where the array elements changes really and we print it normally

public class q14 {
    public static void main(String[] args) {

        int [] arr = {13,5,2,90,10,44,21,10}; // Input array
        int x = arr.length; // Storing length of the array in the variable
        int i = 0; // This will track the array index from the front
        int j = (x-1); // This will track the element from the back by the maximum index -1
        int swap = 0; // Tempeorary stores the value
        while(i<j){ // Loop will work only till i is less than j which means i index is lower than the back
         swap = arr[i];
         arr[i] = arr[j];
         arr[j] = swap;
         i++; // We increment the i 
         j--; // We decrement the j so when it merges with middle index 
        }

        for(int ele : arr){ // Using for each loop to print array
            System.out.print(ele);
        }

    }
}

// As we are not printing the array in some manner rather we are chaning the array position