import java.time.LocalDateTime;
import java.time.Duration;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class Main {
    // Configuration
    private static final int TOTAL_SLOTS = 10;
    private static List<parkingSlot> parkingSlots = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initializeParkingSlots();
        runApplication();
    }

    private static void initializeParkingSlots() {
        for (int i = 1; i <= TOTAL_SLOTS; i++) {
            parkingSlots.add(new parkingSlot(i));
        }
    }

    private static void runApplication() {
        while (true) {
            try {
                printMenu();
                int choice = scanner.nextInt();
                scanner.nextLine(); // consume newline

                switch (choice) {
                    case 1 -> handleEntry();
                    case 2 -> handleExit();
                    case 3 -> viewSlots();
                    case 4 -> {
                        System.out.println("Exiting system... Goodbye!");
                        return;
                    }
                    default -> System.out.println("Invalid option! Please choose 1-4.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid number.");
                scanner.nextLine(); // clear invalid input
            }
        }
    }

    private static void handleEntry() {
        // 1. Check Availability first
        parkingSlot slot = findAvailableSlot();
        if (slot == null) {
            System.out.println("\nLOT FULL! No available slots.");
            return;
        }

        // 2. Input Vehicle Type
        System.out.print("Enter Vehicle Type (Car/Motorcycle): ");
        String type = scanner.nextLine().trim();

        // 3. IMMEDIATE VALIDATION
        // We check the type BEFORE asking for the plate number
        Vehicle vehicle;
        if (type.equalsIgnoreCase("Car")) {
            System.out.print("Enter Plate Number: ");
            String plate = scanner.nextLine().trim().toUpperCase();
            vehicle = new Car(plate);
        } else if (type.equalsIgnoreCase("Motorcycle")) {
            System.out.print("Enter Plate Number: ");
            String plate = scanner.nextLine().trim().toUpperCase();
            vehicle = new Motorcycle(plate);
        } else {
            // This will now trigger right after the type is entered
            System.out.println("Invalid vehicle type! Please enter 'Car' or 'Motorcycle'.");
            return;
        }

        // 4. Ticket Generation & Linking
        Ticket ticket = new Ticket(vehicle.getPlateNumber(), slot.getSlotId(), vehicle.getEntryTime());
        vehicle.setTicketID(ticket.getTicketID());

        // 5. Assign Slot
        slot.setVehicle(vehicle);
        slot.setStatus("Occupied");

        System.out.println("\n" + ticket);
        System.out.println("Vehicle parked successfully!");
    }

    private static void handleExit() {
        System.out.print("Enter Ticket ID or Plate Number: ");
        String searchKey = scanner.nextLine().trim().toUpperCase();

        // Search by both Ticket ID and Plate Number for better user experience
        parkingSlot slot = findSlotBySearchKey(searchKey);

        if (slot == null) {
            System.out.println("[!] Search failed. Vehicle not found.");
            return;
        }

        Vehicle v = slot.getVehicle();
        long hours = calculateBillingHours(v.getEntryTime());
        double fee = v.calculateFee(hours);

        // Display Exit Summary
        System.out.println("\n========== EXIT RECEIPT ============");
        System.out.println("Ticket ID:    " + v.getTicketID());
        System.out.println("Plate Number: " + v.getPlateNumber());
        System.out.println("Duration:     " + hours + " Hour(s)");
        System.out.println("Total Fee:    PHP " + String.format("%.2f", fee));
        System.out.println("==================================");

        // Step 6: Release Slot & Cleanup
        slot.setVehicle(null);
        slot.setStatus("Available");
        System.out.println("Payment processed. Have a safe drive!");
    }

    // --- Helper Methods for Clean Code ---

    private static long calculateBillingHours(LocalDateTime entry) {
        long hours = Duration.between(entry, LocalDateTime.now()).toHours();
        return (hours < 1) ? 1 : hours; // Minimum 1-hour charge
    }

    private static parkingSlot findAvailableSlot() {
        return parkingSlots.stream()
                .filter(s -> s.getStatus().equals("Available"))
                .findFirst()
                .orElse(null);
    }

    private static parkingSlot findSlotBySearchKey(String key) {
        for (parkingSlot slot : parkingSlots) {
            Vehicle v = slot.getVehicle();
            if (v != null && (v.getTicketID().equals(key) || v.getPlateNumber().equals(key))) {
                return slot;
            }
        }
        return null;
    }

    private static void printMenu() {
        System.out.println("\n === PARKING MANAGEMENT SYSTEM === ");
        System.out.println("[1] Vehicle Entry | [2] Vehicle Exit | [3] View Slots | [4] Quit");
        System.out.print("Choose Option: ");
    }

    private static void viewSlots() {
        System.out.println("\nID\tSTATUS\t\tTICKET ID\tPLATE");
        System.out.println("--------------------------------------------------");
        for (parkingSlot slot : parkingSlots) {
            String id = (slot.getVehicle() != null) ? slot.getVehicle().getTicketID() : "---";
            String plate = (slot.getVehicle() != null) ? slot.getVehicle().getPlateNumber() : "---";
            System.out.printf("%d\t%-12s\t%-10s\t%s%n",
                    slot.getSlotId(), slot.getStatus(), id, plate);
        }
    }
}