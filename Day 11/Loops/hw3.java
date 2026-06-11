

public class hw3{

    public static int odd(){

        for(int i = 1; i<101; i++){
            System.out.println((i%3==0) ? i : ' ') ;        
            /*if(i%3 == 0)
            System.out.println(i);*/
        }
        return 0;
    }

    public static void main(String [] args){
    
        odd();

    }
}