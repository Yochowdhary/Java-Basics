public class car {

    int noOFWheels;
    String colour;
    float maxSpeed;
    float currentFuelInLiters = 0;
    float addFuel;

    public void drive(){

        System.out.print("Car is Driving");
        if(currentFuelInLiters == 0){
            System.out.print("Fuel is not left");}
        else if(currentFuelInLiters < 5){
            System.out.print("Reserve mode and run");
        }
        
        currentFuelInLiters -- ; 
        }

    public float addFuel(float fuel){

        currentFuelInLiters += fuel;

        return fuel;

    }

    public void showCurrentFuel(){

        System.out.print(currentFuelInLiters);
        
    }
    }