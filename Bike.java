public class Bike extends Vehicle {

    public Bike(String id, String brand, String model, double dailyRate) {
        super(id, brand, model, dailyRate);
    }

    @Override
    public double calculateCost(int days) {
        return (days * getDailyRate()); // same, but extendable
    }
}
