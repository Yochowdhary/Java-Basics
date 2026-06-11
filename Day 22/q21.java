public class q21 {
    public static void main(String[] args){
        int[] arr = {1,5,3,6,2,8,10,4,3};
        int length = arr.length-1;
        for(int i = 0; i<arr.length;i++){
            if(i-1<0){
                arr[i] = arr[length];
            }
            else{
                arr[i-1] = arr[i];
            }
        }

        for(int ele : arr){
            System.out.print(ele);
        }
    }
}