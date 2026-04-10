public class Car extends Vehicle {

    public Car(String id, String brand, String model, double dailyRate) {
        super(id, brand, model, dailyRate);
    }

    @Override
    public double calculateCost(int days) {
        return days * getDailyRate();
    }
}
