// Printing the Rotated version of an Array

public class q15{
    public static void main(String[]args){
        int [] arr = {1,2,3,4,5,6,7,8,9,10};
        int x = arr.length;
        int ques = 3; // How muh rotation we want 
        for (int i = (ques); (x-(ques))>i; i++){ // Printing elements except first 3 as required
            System.out.print(arr[i] + " ");}
            for(int n = 0; n<=ques; n++){ // Then printing only the first 3 elements that was not printed that time
                System.out.print(arr[n] + " "); // All gets merged and output is shown
        }
    }
}
