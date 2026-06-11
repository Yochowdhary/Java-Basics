import java.util.Scanner;

public class revision {


    public static void main(String[] agrgs) {

      System.out.print("Enter the input ");
      Scanner input = new Scanner(System.in);
      String Name = input.nextLine(); 

      if("YChowdhary".equals(Name)) {

        System.out.print("Matched");
        

      }
      else if (!Name.equals("Ychowdahry")) {

        System.out.print("NotMatched");
      } 



    }
}