public class experiment1{

    public static class Choose{

    int grade;
    int roll;
    String Name;

    Choose(int a){

        grade = a;

    }
    
    }
    
    public static int add(int a, int b){

        int sum = a+b;
        return sum;
    }

    public static int multi(int a, int b){
        int sum = a*b;
        return sum;
    }

    public static void main(String[] args) {

        
       int result = multi(100,200);

        Choose choosed = new Choose(result);
        System.out.println(choosed.grade + " " + choosed.Name + " " + choosed.roll);

        int result2 = add(100,200);

        Choose chossed = new Choose(result2);
        System.out.print(chossed.grade);

    
    }
}