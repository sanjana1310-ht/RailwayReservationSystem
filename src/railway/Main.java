package railway;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		RailwayService service =new RailwayService();
		
		int choice;
		
		do {
			
			System.out.println("\n===== RAILWAY RESERVATION SYSTEM =====");
			
			
        System.out.println("1. View All Trains");
        System.out.println("2. Search Train");
        System.out.println("3. Book Ticket");
        System.out.println("4. View Ticket Details");
        System.out.println("5. Cancel Ticket");
        System.out.println("6. Check Seat Availability");
        System.out.println("7. View All Bookings");
        System.out.println("8. Exit");

        System.out.print("Enter your choice: ");
        choice = sc.nextInt();
			
        switch (choice) {

        case 1:
            service.displayAllTrains();
            break;

        case 2:
            System.out.print("Enter Train Number: ");
            int trainNumber = sc.nextInt();
            service.searchTrain(trainNumber);
            break;

        case 3:
            sc.nextLine();

            System.out.print("Enter Passenger Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter Gender: ");
            String gender = sc.nextLine();

            System.out.print("Enter Train Number: ");
            int trainNo = sc.nextInt();

            System.out.print("Enter Number of Seats: ");
            int seats = sc.nextInt();

            try {
                service.bookTicket(name, age, gender,
                        trainNo, seats);
            } catch (SeatNotAvailableException e) {
                System.out.println(e.getMessage());
            }
            break;

        case 4:
            System.out.print("Enter Booking ID: ");
            int bookingId = sc.nextInt();
            service.viewTicket(bookingId);
            break;

        case 5:
            System.out.print("Enter Booking ID: ");
            int cancelId = sc.nextInt();
            service.cancelTicket(cancelId);
            break;

        case 6:
            System.out.print("Enter Train Number: ");
            int seatTrainNo = sc.nextInt();
            service.checkSeatAvailability(seatTrainNo);
            break;

        case 7:
            service.displayAllBookings();
            break;

        case 8:
            System.out.println("Thank you for using Railway Reservation System!");
            break;

        default:
            System.out.println("Invalid choice! Please try again.");
    }

} while (choice != 8);

sc.close();
}
}
		

	


