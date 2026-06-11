// Sum using Array

public class q1{
    public static void main(String[] args){

        int [] array = {0,1,2,3,4,5,6,7,8,9};
        int sum = 0;

        for (int i = 0; i< 10; i++){
            sum += array[i];
        }
        System.out.print(sum);
        
        for (int i : array){
            System.out.print(" "+i+" ");
        }

    }

}