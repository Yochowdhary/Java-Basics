public class q2{
    public static void main(String[] args){
        int[] max = {1,2,3,4,5,10,15,60,20};
        int nowMax = 0;
        int what = 0;
        for(int i = 0; i<max.length;i++){
            if (max[i]>nowMax){
                nowMax = max[i];
                what = 1;
                
            }
            else{
                what = 2;
            }
        }

        if (what == 1){
            System.out.print(nowMax);
        }
        else if(what == 2){
            System.out.print(nowMax);
        }
    }
}