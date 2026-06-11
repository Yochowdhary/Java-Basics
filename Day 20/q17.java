// Mising number in Array => Not completed :(

public class q17 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 5, 6, 7};

        int length = arr.length;
        int value = 0;

        for (int i = 0; i < length - 1; i++) {
            boolean found = false;

            for (int n = 0; n < length; n++) {
                if ((arr[i] + 1) == arr[n]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                value = arr[i] + 1;
                break;
            }
        }

        System.out.println(value);
    }
}
