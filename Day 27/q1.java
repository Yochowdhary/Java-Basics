public class q1{
    public static void main(String[] args) {
        int [] arr = {90,23,4,13,19,10};

        int temp;

        for(int i=1; i<arr.length; i++){
            int j = i;
            while(j>0 && arr[j]<arr[j-1]){
                    temp = arr[j-1];
                    arr[j-1] = arr[j];
                    arr[j] = temp;
                j--;

                }
            }

        for(int ele : arr){
            System.out.print(ele+" ");
        }
    }
}