public class parkingSlot {
    private int slotId;
    private String status;
    private Vehicle vehicle;

    public parkingSlot(int slotId) {
        this.slotId = slotId;
        this.status = "Available";
        this.vehicle = null;
    }

    // Getters and Setters
    public int getSlotId() {
        return slotId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }
}