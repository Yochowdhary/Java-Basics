public class complex{
    public static class comnum{
        int x;
        int y;
        char i;


    comnum(int x, int y, char i){

        this.x = x;
        this.y = y;
        this.i = i;

    }


    void add(comnum z){
        x += z.x;
        y += z.y;
    }

    void print(){
        System.out.print(this.x + "+" + this.y + i);
       
    }
}

    public static void main(String[] args) {
        comnum Com = new comnum(10, 7, 'i');
        Com.print();


    }
}