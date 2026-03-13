import java.util.*;

class ParkingSpot {
    String licensePlate;
    long entryTime;
    String status;

    ParkingSpot() {
        status = "EMPTY";
    }
}

public class ParkingLot {

    private ParkingSpot[] table;
    private int size;
    private int occupied = 0;
    private int totalProbes = 0;

    public ParkingLot(int capacity) {
        size = capacity;
        table = new ParkingSpot[size];

        for (int i = 0; i < size; i++)
            table[i] = new ParkingSpot();
    }
    private int hash(String plate) {
        return Math.abs(plate.hashCode()) % size;
    }
    public void parkVehicle(String plate) {

        int index = hash(plate);
        int probes = 0;

        while (table[index].status.equals("OCCUPIED")) {
            index = (index + 1) % size;
            probes++;
        }

        table[index].licensePlate = plate;
        table[index].entryTime = System.currentTimeMillis();
        table[index].status = "OCCUPIED";

        occupied++;
        totalProbes += probes;

        System.out.println("Vehicle " + plate +
                " parked at spot #" + index +
                " (" + probes + " probes)");
    }
    public void exitVehicle(String plate) {

        int index = hash(plate);

        while (table[index].status.equals("OCCUPIED")) {

            if (table[index].licensePlate.equals(plate)) {

                long duration =
                        (System.currentTimeMillis() - table[index].entryTime) / 60000;

                double fee = duration * 0.1;

                table[index].status = "EMPTY";
                table[index].licensePlate = null;

                occupied--;

                System.out.println("Vehicle " + plate +
                        " exited from spot #" + index);
                System.out.println("Duration: " + duration +
                        " minutes, Fee: $" + fee);

                return;
            }

            index = (index + 1) % size;
        }

        System.out.println("Vehicle not found");
    }
    public void getStatistics() {

        double occupancy = (occupied * 100.0) / size;
        double avgProbes = occupied == 0 ? 0 :
                (double) totalProbes / occupied;

        System.out.println("\nParking Statistics");
        System.out.println("Occupancy: " + occupancy + "%");
        System.out.println("Average Probes: " + avgProbes);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter parking capacity: ");
        int capacity = sc.nextInt();
        sc.nextLine();

        ParkingLot lot = new ParkingLot(capacity);

        while (true) {

            System.out.println("\n1. Park Vehicle");
            System.out.println("2. Exit Vehicle");
            System.out.println("3. Show Statistics");
            System.out.println("4. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.print("Enter license plate: ");
                String plate = sc.nextLine();

                lot.parkVehicle(plate);

            } else if (choice == 2) {

                System.out.print("Enter license plate: ");
                String plate = sc.nextLine();

                lot.exitVehicle(plate);

            } else if (choice == 3) {

                lot.getStatistics();

            } else {
                break;
            }
        }

        sc.close();
    }
}