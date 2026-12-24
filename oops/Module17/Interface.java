package oops.Module17;

public class Interface {
    public static void main(){
       Car1 car = new ElectricCar1();
       car.start();
       car.accelerate();
       car.brake();
    }
}

interface Car1 {
    void start();

    void accelerate();

    void brake();

}


class FuelCar1 implements Car1{

    @Override 
   public void start(){
        System.out.println("fuel car has started");
    }

    @Override 
   public void accelerate(){
        System.out.println("fuelCar is accelerating at 10km/h");
    }

    @Override 
    public void brake(){
        System.out.println("fuelcar is breaking 5km/h");
    }
}

class ElectricCar1 implements Car1{

    @Override 
   public void start(){
        System.out.println("electric car has started");
    }
    
 @Override 
  public void accelerate(){
        System.out.println("electricCar is accelerating at 10km/h");
    }

    @Override 
  public   void brake(){
        System.out.println("electriccar is breaking 5km/h");
    }
}