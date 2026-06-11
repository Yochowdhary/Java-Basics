public class q1{
    public static void main(String[] args) {
        int[] arr = {2,0,3,0,5,9,0,1};
        int length = arr.length-1;
        int temp = 0;


        for(int i = 0; i<length; i++){
            for(int n =0;n<length; n++){
                if(arr[n] == 0){
                   temp = arr[n+1];
                   arr[n+1] = arr[n];
                   arr[n] = temp;
                }
            }
        }

        for(int ele : arr){
            System.out.print(ele);

        }
    }
}