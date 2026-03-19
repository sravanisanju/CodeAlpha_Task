import java.util.*;
import java.io.*;

class Room {
    int roomNumber;
    String category;
    double price;
    boolean isBooked;

    Room(int roomNumber, String category, double price) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
        this.isBooked = false;
    }
}

class Reservation {
    String customerName;
    int roomNumber;
    String category;

    Reservation(String customerName, int roomNumber, String category) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.category = category;
    }
}

class HotelSystem {

    ArrayList<Room> rooms = new ArrayList<>();
    ArrayList<Reservation> reservations = new ArrayList<>();

    void initializeRooms() {
        rooms.add(new Room(101, "Standard", 1000));
        rooms.add(new Room(102, "Standard", 1000));
        rooms.add(new Room(201, "Deluxe", 2000));
        rooms.add(new Room(202, "Deluxe", 2000));
        rooms.add(new Room(301, "Suite", 3000));
    }

    void showAvailableRooms() {
        System.out.println("\n===== AVAILABLE ROOMS =====");

        for (Room r : rooms) {
            if (!r.isBooked) {
                System.out.println("Room: " + r.roomNumber +
                        " | Type: " + r.category +
                        " | Price: " + r.price);
            }
        }
    }

    void bookRoom(Scanner scanner) {
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter room number: ");
        int roomNum = scanner.nextInt();
        scanner.nextLine();

        for (Room r : rooms) {
            if (r.roomNumber == roomNum && !r.isBooked) {

                System.out.println("Payment of " + r.price + " successful!");

                r.isBooked = true;
                reservations.add(new Reservation(name, roomNum, r.category));

                saveToFile();

                System.out.println("Room booked successfully!");
                return;
            }
        }

        System.out.println("Room not available!");
    }

    void cancelReservation(Scanner scanner) {
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        Iterator<Reservation> iterator = reservations.iterator();

        while (iterator.hasNext()) {
            Reservation res = iterator.next();

            if (res.customerName.equalsIgnoreCase(name)) {

                for (Room r : rooms) {
                    if (r.roomNumber == res.roomNumber) {
                        r.isBooked = false;
                    }
                }

                iterator.remove();
                saveToFile();

                System.out.println("Reservation cancelled!");
                return;
            }
        }

        System.out.println("No reservation found!");
    }

    void viewReservations() {
        System.out.println("\n===== BOOKING DETAILS =====");

        for (Reservation r : reservations) {
            System.out.println("Name: " + r.customerName +
                    " | Room: " + r.roomNumber +
                    " | Type: " + r.category);
        }
    }

    void saveToFile() {
        try {
            FileWriter writer = new FileWriter("reservations.txt");

            for (Reservation r : reservations) {
                writer.write(r.customerName + "," + r.roomNumber + "," + r.category + "\n");
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving data!");
        }
    }

    void loadFromFile() {
        try {
            File file = new File("reservations.txt");

            if (!file.exists()) return;

            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] data = line.split(",");

                String name = data[0];
                int roomNum = Integer.parseInt(data[1]);
                String category = data[2];

                reservations.add(new Reservation(name, roomNum, category));

                for (Room r : rooms) {
                    if (r.roomNumber == roomNum) {
                        r.isBooked = true;
                    }
                }
            }

            fileScanner.close();

        } catch (Exception e) {
            System.out.println("Error loading data!");
        }
    }
}

public class HotelReservationSystem {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        HotelSystem hotel = new HotelSystem();

        hotel.initializeRooms();
        hotel.loadFromFile();

        while (true) {
            try {
                System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
                System.out.println("1. View Available Rooms");
                System.out.println("2. Book Room");
                System.out.println("3. Cancel Reservation");
                System.out.println("4. View Bookings");
                System.out.println("5. Exit");

                System.out.print("Enter choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {

                    case 1:
                        hotel.showAvailableRooms();
                        break;

                    case 2:
                        hotel.bookRoom(scanner);
                        break;

                    case 3:
                        hotel.cancelReservation(scanner);
                        break;

                    case 4:
                        hotel.viewReservations();
                        break;

                    case 5:
                        System.out.println("Exiting...");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (InputMismatchException e) {
                System.out.println("Enter valid input!");
                scanner.nextLine();
            }
        }
    }
}