package oops.Module17;

public class Abstract {
    public static void main(String[] args){

          car b = new  ElectricCar();
           b.start();
           b.accelerate();
           b.brake();
    }
}

abstract class car{
    void start(){
        System.out.println("car started");
    }

   abstract void accelerate();

    abstract void brake();
}

class FuelCar extends car{

    @Override 
   void accelerate(){
        System.out.println("fuelCar is accelerating at 10km/h");
    }

    @Override 
    void brake(){
        System.out.println("fuelcar is breaking 5km/h");
    }
}

class ElectricCar extends car{
 @Override 
   void accelerate(){
        System.out.println("electricCar is accelerating at 10km/h");
    }

    @Override 
    void brake(){
        System.out.println("electriccar is breaking 5km/h");
    }
}

