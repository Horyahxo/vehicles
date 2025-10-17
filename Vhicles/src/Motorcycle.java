public class Motorcycle extends Vehicle  {
   private int engineCapacity;

public Motorcycle (String model, String country, int year, int engineCapacity){
     super(model,country,year);
this.engineCapacity = engineCapacity;
}

public int getEngineCapacity(){
return engineCapacity;
}

public void setEngineCapacity(int engineCapacity){
this.engineCapacity=engineCapacity;
}

@Override
public void displayInfo(){
  System.out.println("Motorcycle model: " + getModel()
        + ", Year: " + getYear()
        + ", Country: " + getCountry()
        + ", Engine Capacity: " + getEngineCapacity() + " cc");
}
}
