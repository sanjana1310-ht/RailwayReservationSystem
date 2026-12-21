package railway;

public class Booking {
	private int bookingId;
	private Passenger passenger;
	private Train train;
	private int numberOfSeats;
	private double totalFare;
	private String bookingStatus;
	
	public Booking(int bookingId, Passenger passenger,Train train,
			int numberOfSeats) {
		this.bookingId=bookingId;
		this.passenger=passenger;
		this.train=train;
		this.numberOfSeats=numberOfSeats;
		this.totalFare=train.getFare()*numberOfSeats;
		this.bookingStatus="Confirmed";
	}

	public int getBookingId() {
		return bookingId;
	}
	
	public Passenger getPassenger() {
		return passenger;
	}
	public Train getTrain() {
		return train;
	}
	
	public int getNumberOfSeats() {
		return numberOfSeats;
	}
	public double getTotalFare() {
		return totalFare;
	}
	public String getBookingStatus() {
		return bookingStatus;
	}
	public void cancelBooking() {
	    bookingStatus = "Cancelled";
	}
	public void displayBooking() {
		System.out.println("\n ====TICKET DETAILS===");
		System.out.println("Booking Id:"+bookingId);
		
		passenger.displayPassenger();
		
		System.out.println("Train Name:"+train.getTrainName());
		System.out.println("Train Number:"+train.getTrainNumber());
		
		System.out.println("Source:"+train.getSource());
		System.out.println("Destination:"+train.getDestination());
		
		System.out.println("Number of Seats:"+numberOfSeats);
		System.out.println("Total Fare Rs."+totalFare);
		System.out.println("Booking Status:"+bookingStatus);
		System.out.println("======================");
	}
}
