import java.io.Serializable;

public abstract class Vehicle implements Serializable {
    private String id;
    private String brand;
    private String model;
    private double dailyRate;
    private boolean available = true;

    public Vehicle(String id, String brand, String model, double dailyRate) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.dailyRate = dailyRate;
    }

    // Encapsulation getters
    public String getId() { return id; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public double getDailyRate() { return dailyRate; }
    public boolean isAvailable() { return available; }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Abstraction
    public abstract double calculateCost(int days);

    @Override
    public String toString() {
        return id + " - " + brand + " " + model +
                " | Rate: $" + dailyRate +
                " | " + (available ? "Available" : "Not Available");
    }
}
