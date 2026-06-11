public class q16{
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        int rotate = 5;
        int temp;
        int count = ((arr.length)-1);
        int j = count;
        for(int i = 0; i<rotate; i++){
            temp = arr[i];
            arr[i] = arr[count];
            arr[count] = temp;
            count --;
        }
        
        for(int ele : arr){
            System.out.print(ele + " ");
        }

    }
}