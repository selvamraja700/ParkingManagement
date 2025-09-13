import java.util.*;

class ParkingSlot {
    int id;
    String type; // CAR or BIKE
    boolean occupied = false;
    String vehicleNumber = "";
    long entryTime;

    ParkingSlot(int id, String type) {
        this.id = id;
        this.type = type;
    }
}

public class ParkingManagement {
    private static final Scanner sc = new Scanner(System.in);
    private static final List<ParkingSlot> slots = new ArrayList<>();

    public static void main(String[] args) {
        initSlots();
        while (true) {
            System.out.println("\n--- Advanced Parking Management ---");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Exit Vehicle");
            System.out.println("3. View Status");
            System.out.println("4. Reserve Slot");
            System.out.println("5. Quit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1 -> parkVehicle();
                case 2 -> exitVehicle();
                case 3 -> showStatus();
                case 4 -> reserveSlot();
                case 5 -> { System.out.println("Exiting..."); return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void initSlots() {
        for (int i = 1; i <= 5; i++) slots.add(new ParkingSlot(i, "CAR"));
        for (int i = 6; i <= 10; i++) slots.add(new ParkingSlot(i, "BIKE"));
    }

    private static void parkVehicle() {
        System.out.print("Enter vehicle number: ");
        String num = sc.nextLine();
        System.out.print("Enter type (CAR/BIKE): ");
        String type = sc.nextLine().toUpperCase();

        for (ParkingSlot s : slots) {
            if (!s.occupied && s.type.equals(type)) {
                s.occupied = true;
                s.vehicleNumber = num;
                s.entryTime = System.currentTimeMillis();
                System.out.println("Vehicle parked at slot " + s.id);
                return;
            }
        }
        System.out.println("No free " + type + " slots available!");
    }

    private static void exitVehicle() {
        System.out.print("Enter vehicle number to exit: ");
        String num = sc.nextLine();

        for (ParkingSlot s : slots) {
            if (s.occupied && s.vehicleNumber.equals(num)) {
                long duration = (System.currentTimeMillis() - s.entryTime) / 1000; // in sec
                double hrs = Math.ceil(duration / 60.0); // 1 min = 1 hr for demo
                double rate = s.type.equals("CAR") ? 20 : 10;
                double bill = hrs * rate;

                System.out.printf("Vehicle %s exited. Duration: %.0f hr(s). Bill: ₹%.2f%n", num, hrs, bill);
                s.occupied = false;
                s.vehicleNumber = "";
                return;
            }
        }
        System.out.println("Vehicle not found!");
    }

    private static void showStatus() {
        System.out.println("Slot\tType\tStatus");
        for (ParkingSlot s : slots) {
            String st = s.occupied ? "OCCUPIED (" + s.vehicleNumber + ")" : "FREE";
            System.out.println(s.id + "\t" + s.type + "\t" + st);
        }
    }

    private static void reserveSlot() {
        System.out.print("Enter vehicle type to reserve (CAR/BIKE): ");
        String type = sc.nextLine().toUpperCase();

        for (ParkingSlot s : slots) {
            if (!s.occupied && s.type.equals(type)) {
                s.occupied = true;
                s.vehicleNumber = "RESERVED";
                System.out.println("Reserved slot " + s.id + " for " + type);
                return;
            }
        }
        System.out.println("No free slots available for reservation!");
    }
}
