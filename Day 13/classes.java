public class classes{

    public static class Run{

        int roll;
        String name; 

    Run(int x, String n){
        roll = x;
        name = n;
    } }

    public static void main(String [] args){
        Run Rrun = new Run(100, "Yc");

        System.out.print(Rrun.name);

    }


}