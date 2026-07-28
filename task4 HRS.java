import java.util.*;
import java.io.*;

class Room {
    int roomNo;
    String category;
    double price;
    boolean available;

    Room(int roomNo, String category, double price) {
        this.roomNo = roomNo;
        this.category = category;
        this.price = price;
        this.available = true;
    }
}

class Reservation {
    String customerName;
    int roomNo;
    String category;
    double amount;

    Reservation(String customerName, int roomNo, String category, double amount) {
        this.customerName = customerName;
        this.roomNo = roomNo;
        this.category = category;
        this.amount = amount;
    }
}

public class HotelReservationSystem {

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Reservation> bookings = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        rooms.add(new Room(101, "Standard", 50));
        rooms.add(new Room(102, "Standard", 50));
        rooms.add(new Room(201, "Deluxe", 90));
        rooms.add(new Room(202, "Deluxe", 90));
        rooms.add(new Room(301, "Suite", 150));

        int choice;

        do {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Booking Details");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    displayRooms();
                    break;

                case 2:
                    bookRoom();
                    break;

                case 3:
                    cancelReservation();
                    break;

                case 4:
                    viewBookings();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 5);
    }

    static void displayRooms() {

        System.out.println("\nAvailable Rooms");

        for (Room r : rooms) {
            if (r.available) {
                System.out.println("Room: " + r.roomNo +
                        " | " + r.category +
                        " | $" + r.price);
            }
        }
    }

    static void bookRoom() {

        displayRooms();

        System.out.print("\nEnter Room Number: ");
        int roomNo = sc.nextInt();
        sc.nextLine();

        for (Room r : rooms) {

            if (r.roomNo == roomNo && r.available) {

                System.out.print("Enter Customer Name: ");
                String name = sc.nextLine();

                System.out.println("\nPayment Amount : $" + r.price);
                System.out.print("Proceed Payment? (yes/no): ");

                String pay = sc.nextLine();

                if (pay.equalsIgnoreCase("yes")) {

                    r.available = false;

                    Reservation res = new Reservation(name,
                            roomNo,
                            r.category,
                            r.price);

                    bookings.add(res);

                    saveBooking(res);

                    System.out.println("\nBooking Successful!");

                    return;
                } else {

                    System.out.println("Payment Cancelled");
                    return;
                }
            }
        }

        System.out.println("Room Not Available.");
    }

    static void cancelReservation() {

        System.out.print("Enter Room Number: ");
        int roomNo = sc.nextInt();

        Iterator<Reservation> it = bookings.iterator();

        while (it.hasNext()) {

            Reservation b = it.next();

            if (b.roomNo == roomNo) {

                it.remove();

                for (Room r : rooms) {
                    if (r.roomNo == roomNo)
                        r.available = true;
                }

                System.out.println("Reservation Cancelled.");

                return;
            }
        }

        System.out.println("Reservation Not Found.");
    }

    static void viewBookings() {

        if (bookings.size() == 0) {
            System.out.println("No Bookings Found.");
            return;
        }

        System.out.println("\nBooking Details");

        for (Reservation b : bookings) {

            System.out.println("---------------------------");
            System.out.println("Customer : " + b.customerName);
            System.out.println("Room No  : " + b.roomNo);
            System.out.println("Category : " + b.category);
            System.out.println("Amount   : $" + b.amount);
            System.out.println("Status   : Confirmed");
        }
    }

    static void saveBooking(Reservation r) {

        try {

            FileWriter fw = new FileWriter("bookings.txt", true);

            fw.write(r.customerName + "," +
                    r.roomNo + "," +
                    r.category + "," +
                    r.amount + "\n");

            fw.close();

        } catch (Exception e) {

            System.out.println("Error Saving File");

        }
    }
}