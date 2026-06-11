// To find two difference of any 2 elements in array which = 2

public class q10{
    public static void main(String [] args){
        int [] input_Array = {10,8,10,40,10,3,2}; // Array with its elements 
        boolean flag = false; // For check mark

        for(int n = 0; n<input_Array.length; n++){ // Outer loop to run at n = 0 and compares it with the innner loops every elements

           for (int i = 1+n; i<input_Array.length; i++){ // compares with the outer loop 2 element with every elements, not comparing itself 

            if((input_Array[n] - input_Array[i]) == 2 ){ // if we found the element 
                flag = true; // Check mark becomes +ve 
                break; // the loop breaks
            }
        }
            if(flag){ // if the inner loop is breaked then this means we found an element that difference is 2
                break; // Then it breaks the outer loop also
            }
        }
        if (flag){ 
            System.out.println("Found ");} // If the cheackmark is true then print found
            else{
                System.out.print("Not Found"); // Else print not found as it is not found 
            }
    }
}

