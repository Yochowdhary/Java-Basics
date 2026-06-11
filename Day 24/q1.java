// Sorting Array in Acending order (Bubble Sort)

public class q1{
    public static void main(String[] args) {
        int[] arr = {0,1,2,3,4,5,6,7};
        int temp = 0;
        int length = arr.length-1;
        int count = 0;
        boolean isSorted = true;

    // Running loop for the length of elements 
    /*for (int j = 0; j<length; j++){
        if(arr[j] > arr[j+1]){
            isSorted = false;
            break;
        }
        else{
            isSorted = true;
        }
    }*/
  
        for(int i =0; i<length; i++){
            for(int n = 0; n<length-i; n++){
                if(arr[n] < arr[n+1]){
                // If the front element is bigger than the current then everything is OK nothing to do
                }
                else {
                 temp = arr[n];
                 arr[n] = arr[n+1];
                 arr[n+1] = temp; // When not then just swap the values 
                 count ++;
            }

        }
        if (count == 0){
            System.out.println("This Worked");
            break;
            
        }
    }


    for(int ele : arr){
        System.out.print(ele);
        }
    }
}