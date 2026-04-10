import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class RentalService {
    private ArrayList<Vehicle> vehicles = new ArrayList<>();
    private final String FILE_NAME = "rental_log.txt";

    public void addVehicle(Vehicle v) {
        vehicles.add(v);
    }

    public void showAvailableVehicles() {
        for (Vehicle v : vehicles) {
            if (v.isAvailable()) {
                System.out.println(v);
            }
        }
    }

    public Vehicle findVehicle(String id) {
        for (Vehicle v : vehicles) {
            if (v.getId().equals(id)) {
                return v;
            }
        }
        return null;
    }

    // File logging
    public void logToFile(String message) {
        try {
            FileWriter writer = new FileWriter(FILE_NAME, true);
            writer.write(message + "\n");
            writer.close();
        } catch (IOException e) {
            System.out.println("Error writing to log file!");
        }
    }

    public void readLogFile() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) {
                System.out.println("Log file is empty.");
                return;
            }
            Scanner reader = new Scanner(file);
            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }
            reader.close();
        } catch (Exception e) {
            System.out.println("Error reading log file.");
        }
    }

    // Rent vehicle logic
    public void rentVehicle(String id, int days, Customer customer) {
        try {
            Vehicle v = findVehicle(id);

            if (v == null) {
                System.out.println("Vehicle not found!");
                return;
            }
            if (!v.isAvailable()) {
                System.out.println("Vehicle already rented!");
                return;
            }

            double cost = v.calculateCost(days);
            v.setAvailable(false);

            System.out.println("Vehicle rented successfully!");
            System.out.println("Customer: " + customer.getName());
            System.out.println("Total Cost: $" + cost);

            logToFile("Customer: " + customer.getName() + " rented " + v.getId() + " for " + days + " days. Total: $" + cost);

        } catch (Exception e) {
            System.out.println("Error occurred while renting vehicle!");
        }
    }
}
