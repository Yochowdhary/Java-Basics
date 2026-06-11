// To find the 2nd largest element in the Array

public class q11{
    public static void main(String[] args) {
        int [] arr = {1,2,4,5,6,8,3};
        int max = arr[0]; // For finding the Max number in the full array
        int secmax = arr[0]; // For finding the 2nd max in array

        for(int i = 0; i<arr.length; i++){
            if (arr[i]> max){
                max = arr[i]; // Stored max element in the max varaiable
            }
        } // THis for loop is done
           
        for(int n= 0; n<arr.length; n++){ // New loop stated and searching for the max number only
            if(arr[n] > secmax && arr[n] < max){ // Main part is here only, comparing the element of array with the secmax (which is 0 only for first time and then comapring same that it should be less than the max one)
                secmax = arr[n]; 
            }
        }

        System.out.print(secmax);

    }
        
}