import java.util.Scanner;

public class VehicleRegistration {
    private Vehicle[] garage = new Vehicle[100];
    private int count = 0;
    private Scanner scanner = new Scanner(System.in);

    public void addVehicle(Vehicle v) {
        if (count < garage.length) {
            garage[count] = v;
            count++;
            System.out.println("Vehicle added: " + v.getModel());
        } else {
            System.out.println("Garage is full.");
        }
    }

    public void addVehicleByUser() {
        System.out.println("Choose the type of Vehicle you would like to add: 1. Car  2. Truck  3. Motorcycle");
        int type = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter model: ");
        String model = scanner.nextLine();

        System.out.print("Enter country: ");
        String country = scanner.nextLine();

        System.out.print("Enter year: ");
        int year = scanner.nextInt();
        scanner.nextLine();

        Vehicle v = null;

        switch (type) {
            case 1: // Car
                System.out.print("Enter number of seats: ");
                int numberOfSeats = scanner.nextInt();
                scanner.nextLine();
                v = new Car(model, country,year, numberOfSeats);
                break;

            case 2: // Truck
                System.out.print("Enter load capacity: ");
                double loadCapacity = scanner.nextDouble();
                scanner.nextLine();
                v = new Truck(model, country,year, loadCapacity);
                break;

            case 3: // Motorcycle
                System.out.print("Enter engine capacity: ");
                int engineCapacity = scanner.nextInt();
                scanner.nextLine();
                v = new Motorcycle(model, country,year, engineCapacity);
                break;

            default:
                System.out.println("Invalid vehicle type.");
                return;
        }

        addVehicle(v);
    }

    // Remove by model
    public void removeVehicle(String model) {
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (garage[i].getModel().equalsIgnoreCase(model)) {
                for (int j = i; j < count - 1; j++) {
                    garage[j] = garage[j + 1];
                }
                garage[count - 1] = null;
                count--;

                System.out.println("The vehicle with the model \"" + model + "\" has been removed.");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("The vehicle with the model \"" + model + "\" could not be found.");
        }
    }

    // Remove by country
    public void removeVehicleByCountry(String country) {
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (garage[i].getCountry().equalsIgnoreCase(country)) {
                for (int j = i; j < count - 1; j++) {
                    garage[j] = garage[j + 1];
                }
                garage[count - 1] = null;
                count--;

                System.out.println("The vehicle with the country \"" + country + "\" has been removed.");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("The vehicle with the country \"" + country + "\" could not be found.");
        }
    }

    // Remove by year
    public void removeVehicle(int year) {
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (garage[i].getYear() == year) {
                for (int j = i; j < count - 1; j++) {
                    garage[j] = garage[j + 1];
                }
                garage[count - 1] = null;
                count--;

                System.out.println("The vehicle with the year \"" + year + "\" has been removed.");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("The vehicle with the year \"" + year + "\" could not be found.");
        }
    }

    public void displayAllVehicles() {
        if (count == 0) {
            System.out.println("The garage is empty.");
        } else {
            for (int i = 0; i < count; i++) {
                garage[i].displayInfo();
            }
        }
    }
}
