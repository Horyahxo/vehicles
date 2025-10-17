import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        VehicleRegistration registration = new VehicleRegistration();
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println("\n=== Garage Management System ===");
            System.out.println("1. Add Vehicle");
            System.out.println("2. Remove Vehicle");
            System.out.println("3. Display All Vehicles");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1: // Add Vehicle
                    registration.addVehicleByUser();
                    break;

                case 2: // Remove Vehicle
                    System.out.println("Delete by: 1. Model  2. Country  3. Year");
                    System.out.print("Choose a remove option: ");
                    int removeOption = scanner.nextInt();
                    scanner.nextLine();

                    switch (removeOption) {
                        case 1: // Remove by model
                            System.out.print("Enter model to remove: ");
                            String model = scanner.nextLine();
                            registration.removeVehicle(model);
                            break;

                        case 2: // Remove by country
                            System.out.print("Enter country to remove: ");
                            String country = scanner.nextLine();
                            registration.removeVehicleByCountry(country);
                            break;

                        case 3: // Remove by year
                            System.out.print("Enter year to remove: ");
                            int year = scanner.nextInt();
                            scanner.nextLine();
                            registration.removeVehicle(year);
                            break;

                        default:
                            System.out.println("Invalid remove option.");
                            break;
                    }
                    break;

                case 3: // Display all vehicles
                    registration.displayAllVehicles();
                    break;

                case 4: // Exit
                    exit = true;
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
                    break;
            }
        }

        scanner.close();
    }
}
