// Missing number in an Array =

public class q18{
    public static void main(String[] args) {

        int [] arr = {1,2,3,4,6,7,8,10};
        int length = arr.length - 1;
        int i = 0;
        int j = i + 1;
        int value = 0;
        boolean flag = false;

        while (i < length) {
            j = i + 1;
            while (j < arr.length) {
                if (arr[i] == arr[j]) {
                    flag = true;
                    break;
                } else {
                    flag = false;
                    value = arr[j];
                    j++;
                }
            }
            i++;
        }

        System.out.print(value);
    }
}
