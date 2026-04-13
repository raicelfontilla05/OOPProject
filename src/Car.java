public class Car extends Vehicle {
    public Car(String plateNumber) {
        super(plateNumber);
    }

    @Override
    public double calculateFee(long hours) {
        return hours * 20.0;
    }
}