import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class Ticket {
    private String ticketID;
    private String plateNumber;
    private int slotId;
    private LocalDateTime entryTime;

    public Ticket(String plateNumber, int slotId, LocalDateTime entryTime) {
        // Generates a unique 8-char ID like "7F3D29A1"
        this.ticketID = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.plateNumber = plateNumber;
        this.slotId = slotId;
        this.entryTime = entryTime;
    }

    public String getTicketID() {
        return ticketID;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format(
                "============================================\n" +
                        "        PARKING TICKET ID           \n" +
                        "          #%s                       \n" +
                        "------------------------------------\n" +
                        "  Plate Number: %s | Slot #: %d              \n" +
                        "  Entry: %s                         \n" +
                        "=======================================",
                ticketID, plateNumber, slotId, entryTime.format(formatter)
        );
    }
}