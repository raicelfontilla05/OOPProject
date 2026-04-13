public class Motorcycle extends Vehicle {
    public Motorcycle(String plateNumber) {
        super(plateNumber);
    }

    @Override
    public double calculateFee(long hours) {
        return hours * 10.0;
    }
}