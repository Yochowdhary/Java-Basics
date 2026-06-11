public class q22{
    public static void main(String[] args) {
        int [] arr = {0,1,1,0,0,1,0,1,0,0,1,1,0,1,1,1};
        int noZero = 0;
        int noOne = 0;

        for(int ele : arr){
            if(ele == 0)
            noZero++;
            else{
            noOne++;
            }
        }

        for(int i = 0; i<=noZero; i++){
            if(noZero == 0){
                
            }
           arr[i] = 0;
        }
        for(int n = noZero; n<=noOne; noOne++){
            arr[n] = 1;
        }

        for(int ele : arr){
            System.out.print(ele);
        }

    }
}