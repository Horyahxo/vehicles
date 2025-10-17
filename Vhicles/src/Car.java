public class Car extends Vehicle {
    private int numberOfSeats;

    public Car (String model, String country, int year, int numberOfSeats){
     super(model,country,year);
this.numberOfSeats = numberOfSeats;
}


public int getNumberOfSeats(){
return numberOfSeats;
}

public void setNumberOfSeats(int numberOfSeats){
this.numberOfSeats=numberOfSeats;
}

@Override
public void displayInfo(){
  System.out.println("Car model: " + getModel()
        + ", Year: " + getYear()
        + ", Country: " + getCountry()
        + ", Number Of Seats: " + getNumberOfSeats());
}
}
