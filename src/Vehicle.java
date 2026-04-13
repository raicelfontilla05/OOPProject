import java.time.LocalDateTime;

public abstract class Vehicle {
    private String plateNumber;
    private LocalDateTime entryTime;
    private String ticketID; // New field

    public Vehicle(String plateNumber) {
        this.plateNumber = plateNumber;
        this.entryTime = LocalDateTime.now();
    }

    // Encapsulation: Getter and Setter for the ID
    public void setTicketID(String ticketID) { this.ticketID = ticketID; }
    public String getTicketID() { return ticketID; }

    public String getPlateNumber() { return plateNumber; }
    public LocalDateTime getEntryTime() { return entryTime; }
    public abstract double calculateFee(long hours);
}