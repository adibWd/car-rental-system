import java.util.Scanner;

public class CarRentalApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RentalService service = new RentalService();

        // Adding vehicles
        service.addVehicle(new Car("C101", "Toyota", "Corolla", 45.0));
        service.addVehicle(new Car("C102", "Honda", "Civic", 55.0));
        service.addVehicle(new Bike("B201", "Yamaha", "FZ", 25.0));

        System.out.println("\n=== Welcome to Car Rental System ===");

        while (true) {
            System.out.println("\n1. Show Available Vehicles");
            System.out.println("2. Rent a Vehicle");
            System.out.println("3. Show Rental Log (File)");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = 0;

            // Input Validation (Error Handling)
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input! Enter numbers only.");
                continue;
            }

            switch (choice) {
                case 1:
                    service.showAvailableVehicles();
                    break;

                case 2:
                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();
                    Customer customer = new Customer(name, phone);

                    System.out.print("Enter Vehicle ID: ");
                    String id = sc.nextLine();

                    System.out.print("Enter Days: ");
                    int days = Integer.parseInt(sc.nextLine());

                    service.rentVehicle(id, days, customer);
                    break;

                case 3:
                    service.readLogFile();
                    break;

                case 4:
                    System.out.println("Exiting system...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
