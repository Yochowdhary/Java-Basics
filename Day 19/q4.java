// Arrays are passed by refernce

public class q4{
    public static void main(String[] args) {
        int [] array = {1,2,3,4,5};
        System.err.println(array[1]);
        newArray(array); // We are sending Arrays to the Function
        System.out.println(array[2]);
    }

    public static void newArray(int [] Dublicate){ // Now the original Array having also name of Dublicate
        Dublicate[2] = 100;
    }
}