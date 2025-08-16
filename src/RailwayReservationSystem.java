import java.util.*;

class Train {
    int trainNumber;
    String trainName;
    String source;
    String destination;
    int totalSeats;
    int availableSeats;

    public Train(int trainNumber, String trainName, String source, String destination, int totalSeats) {
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
    }

    public boolean bookSeat() {
        if (availableSeats > 0) {
            availableSeats--;
            return true;
        }
        return false;
    }

    public boolean cancelSeat() {
        if (availableSeats < totalSeats) {
            availableSeats++;
            return true;
        }
        return false;
    }

    public void displayInfo() {
        System.out.println("Train No: " + trainNumber + " | Name: " + trainName +
                " | From: " + source + " | To: " + destination +
                " | Available Seats: " + availableSeats);
    }
}

class Booking {
    String passengerName;
    int trainNumber;

    public Booking(String passengerName, int trainNumber) {
        this.passengerName = passengerName;
        this.trainNumber = trainNumber;
    }
}

public class RailwayReservationSystem {
    private static List<Train> trains = new ArrayList<>();
    private static List<Booking> bookings = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        initializeTrains();

        while (true) {
            System.out.println("\n===== Railway Reservation System =====");
            System.out.println("1. View Trains");
            System.out.println("2. Book Ticket");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. View Bookings");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    viewTrains();
                    break;
                case 2:
                    bookTicket();
                    break;
                case 3:
                    cancelTicket();
                    break;
                case 4:
                    viewBookings();
                    break;
                case 5:
                    System.out.println("Thank you for using the system!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void initializeTrains() {
        trains.add(new Train(101, "Express A", "City1", "City2", 5));
        trains.add(new Train(102, "Express B", "City3", "City4", 3));
        trains.add(new Train(103, "Express C", "City5", "City6", 4));
    }

    private static void viewTrains() {
        for (Train train : trains) {
            train.displayInfo();
        }
    }

    private static void bookTicket() {
        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Train Number: ");
        int trainNo = sc.nextInt();
        sc.nextLine();

        Train selectedTrain = findTrain(trainNo);
        if (selectedTrain != null) {
            if (selectedTrain.bookSeat()) {
                bookings.add(new Booking(name, trainNo));
                System.out.println("Booking successful!");
            } else {
                System.out.println("No seats available!");
            }
        } else {
            System.out.println("Train not found!");
        }
    }

    private static void cancelTicket() {
        System.out.print("Enter Passenger Name to Cancel: ");
        String name = sc.nextLine();
        Iterator<Booking> it = bookings.iterator();
        boolean cancelled = false;

        while (it.hasNext()) {
            Booking booking = it.next();
            if (booking.passengerName.equalsIgnoreCase(name)) {
                Train train = findTrain(booking.trainNumber);
                if (train != null && train.cancelSeat()) {
                    it.remove();
                    System.out.println("Cancellation successful!");
                    cancelled = true;
                }
                break;
            }
        }

        if (!cancelled) {
            System.out.println("No booking found for passenger.");
        }
    }

    private static void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }
        for (Booking booking : bookings) {
            System.out.println("Passenger: " + booking.passengerName +
                    " | Train No: " + booking.trainNumber);
        }
    }

    private static Train findTrain(int trainNo) {
        for (Train train : trains) {
            if (train.trainNumber == trainNo) {
                return train;
            }
        }
        return null;
    }
}

