// To search in Array 

public class q9{
    public static void main(String[] args) {
        int [] array = {10,40,200,43,29,2};
        int x = 0; // Value that needed to be Searched
        int found = 0; // checker variable (not used)

        for(int i = 0; i<array.length; i++){
            if(array[i] == x){ // If value is there
                System.out.println("YES " + x + " is Present in Array");
                found = 1; // If found then set to 0 
                break; // break the if statement
            }
            else { // Not found the element 
               found = 0;
            }
        }

        if(found == 0){
            System.out.print("NOT FOUND");
        }
    }
}