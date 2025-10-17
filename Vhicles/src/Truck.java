public class Truck extends Vehicle {
    private double loadCapacity;

public Truck (String model, String country, int year, double loadCapacity){
     super(model,country,year);
this.loadCapacity = loadCapacity;
}

public double getLoadCapacity(){
return loadCapacity;
}

public void setLoadCapacity(double loadCapacity){
this.loadCapacity=loadCapacity;
}

@Override
public void displayInfo(){
  System.out.println("Truck model: " + getModel()
        + ", Year: " + getYear()
        + ", Country: " + getCountry()
        + ", Load Capacity: " + getLoadCapacity() + " kg");
}
}
