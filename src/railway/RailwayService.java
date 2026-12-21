package railway;

import java.util.HashMap;
import java.util.Map;

public class RailwayService {
	
	private Map<Integer,Train> trains=new HashMap<>();
	private Map<Integer,Booking> bookings=new HashMap<>();
	
	private int bookingCounter=1001;
	private int passengerCounter=1;
	
	public RailwayService() {
		trains.put(101, new Train(101,"Rajdhani Express","Mumbai","Delhi",100,1500));
		trains.put(102,  new Train(102,"Duronto Express","Pune","Delhi",80,1200));
		trains.put(103, new Train(103,"Deccan Express","Mumbai","Pune",60,500));
	}

	public void displayAllTrains() {
		
		System.out.println("\n====AVAILABLE TRAINS====");
		
		for(Train train:trains.values()) {
			train.displayTrain();
		}
	}
	
	public void searchTrain(int trainNumber) {
		
		Train train=trains.get(trainNumber);
		
		if(train==null) {
			System.out.println("Train not found!");
		}else {
			train.displayTrain();
		}
	}
	 public void bookTicket(String name, int age,
	            String gender, int trainNumber, int seats)
	            throws SeatNotAvailableException {

	        Train train = trains.get(trainNumber);

	        if (train == null) {
	            System.out.println("Train not found!");
	            return;
	        }

	        if (seats <= 0) {
	            System.out.println("Please enter a valid number of seats!");
	            return;
	        }

	        if (seats > train.getAvailableSeats()) {
	            throw new SeatNotAvailableException(
	                    "Sorry! Not enough seats available.");
	        }

	        Passenger passenger = new Passenger(
	                passengerCounter++, name, age, gender);

	  

	        for (int i = 0; i < seats; i++) {
	            train.bookSeat();
	        }

	        Booking booking = new Booking(
	                bookingCounter++, passenger, train, seats);

	        bookings.put(booking.getBookingId(), booking);

	        System.out.println("Ticket booked successfully!");
	        booking.displayBooking();
	    }

	    
	    public void viewTicket(int bookingId) {

	        Booking booking = bookings.get(bookingId);

	        if (booking == null) {
	            System.out.println("Booking not found!");
	        } else {
	            booking.displayBooking();
	        }
	    }

	    // Cancel ticket
	    public void cancelTicket(int bookingId) {

	        Booking booking = bookings.get(bookingId);

	        if (booking == null) {
	            System.out.println("Booking not found!");
	            return;
	        }

	        if (booking.getBookingStatus().equals("Cancelled")) {
	            System.out.println("Ticket is already cancelled!");
	            return;
	        }

	        Train train = booking.getTrain();

	        for (int i = 0; i < booking.getNumberOfSeats(); i++) {
	            train.cancelSeat();
	        }

	        booking.cancelBooking();

	        System.out.println("Ticket cancelled successfully!");
	    }

	    // Check available seats
	    public void checkSeatAvailability(int trainNumber) {

	        Train train = trains.get(trainNumber);

	        if (train == null) {
	            System.out.println("Train not found!");
	        } else {
	            System.out.println("Available seats: "
	                    + train.getAvailableSeats());
	        }
	    }

	    // Display all bookings
	    public void displayAllBookings() {

	        if (bookings.isEmpty()) {
	            System.out.println("No bookings available!");
	            return;
	        }

	        for (Booking booking : bookings.values()) {
	            booking.displayBooking();
	        }
	    }
}
	

