public class inheritance{
    public static class animal{
        int No_of_Legs;
        String Species;

    }

    public static class human extends animal{
        String mYname; 
        }

        public static void main(String[] args) {
            human Human = new human();
            System.out.print(Human.No_of_Legs+" "+ Human.mYname);
        }
}

