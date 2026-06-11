public class q3{
    public static void main(String[] args) {
        int Min;
        int[] arraymin = {1,2,3,4,5,6,-1};
        Min = arraymin[0];

        for (int i = 0; i<arraymin.length; i++){

            if (Min > arraymin[i]) {
                Min = arraymin[i];
            }
        }
        System.out.print(Min); 
        System.out.print((Min));
    }
}
