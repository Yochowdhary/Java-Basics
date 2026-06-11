public class q1{
    public static void main(String[] args) {
        int[] arr = {20,39,40,91,30,24,0};
        int temp;

        for(int i = 0; i<arr.length-1; i++){
            int min = Integer.MIN_VALUE;
            int mindex = -1;
            for(int j=i; j<arr.length;j++){
                if(arr[j]>min){
                    min = arr[j];
                    mindex = j;
                }
            }
        temp = arr[i];
        arr[i] = arr[mindex];
        arr[mindex] = temp;

        }

        for(int n =0; n<arr.length; n++){
            System.out.print(arr[n]+ " ");
        }
    }
}