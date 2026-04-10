import java.util.Scanner;

public class BusReservationSystem {

    static int seats[] = new int[10];

    // Binary Search
    static int binarySearch(int seatNo) {
        if (seatNo < 1 || seatNo > 10)
            return -1;

        int low = 0, high = seats.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (mid == seatNo - 1)
                return mid;
            else if (mid < seatNo - 1)
                low = mid + 1;
            else
                high = mid - 1;
        }
        return -1;
    }

    // Book Seat
    static void bookSeat(int seatNo) {
        int index = binarySearch(seatNo);

        if (index == -1) {
            System.out.println("Invalid seat number!");
            return;
        }

        if (seats[index] == 1) {
            System.out.println("Seat already booked!");
        } else {
            seats[index] = 1;
            System.out.println("Seat " + seatNo + " booked successfully.");
        }
    }

    // Cancel Seat
    static void cancelSeat(int seatNo) {
        int index = binarySearch(seatNo);

        if (index == -1) {
            System.out.println("Invalid seat number!");
            return;
        }

        if (seats[index] == 0) {
            System.out.println("Seat already available!");
        } else {
            seats[index] = 0;
            System.out.println("Seat " + seatNo + " cancelled successfully.");
        }
    }

    // Display Seats
    static void displaySeats() {
        System.out.println("\nSeat Status:");
        for (int i = 0; i < seats.length; i++) {
            if (seats[i] == 0)
                System.out.println("Seat " + (i + 1) + " : Available");
            else
                System.out.println("Seat " + (i + 1) + " : Booked");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice, seatNo;

        do {
            System.out.println("\n--- Bus Reservation System ---");
            System.out.println("1. View Seats");
            System.out.println("2. Book Seat");
            System.out.println("3. Cancel Seat");
            System.out.println("4. Search Seat");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displaySeats();
                    break;

                case 2:
                    System.out.print("Enter seat number to book: ");
                    seatNo = sc.nextInt();
                    bookSeat(seatNo);
                    break;

                case 3:
                    System.out.print("Enter seat number to cancel: ");
                    seatNo = sc.nextInt();
                    cancelSeat(seatNo);
                    break;

                case 4:
                    System.out.print("Enter seat number to search: ");
                    seatNo = sc.nextInt();
                    int index = binarySearch(seatNo);

                    if (index != -1) {
                        if (seats[index] == 0)
                            System.out.println("Seat found. Status: Available");
                        else
                            System.out.println("Seat found. Status: Booked");
                    } else {
                        System.out.println("Invalid seat number!");
                    }
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }
}