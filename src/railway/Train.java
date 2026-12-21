package railway;

public class Train {
	private int trainNumber;
	private String trainName;
	private String source;
	private String destination;
	private int totalSeats;
	private int availableSeats;
	private double fare;
	
	
	public Train(int trainNumber, String trainName, String source, String destination, int totalSeats,
			double fare) {
		this.trainNumber=trainNumber;
		this.trainName=trainName;
		this.source=source;
		this.destination=destination;
		this.totalSeats=totalSeats;
		this.availableSeats=totalSeats;
		this.fare=fare;
	}
	
	public int getTrainNumber() {
		return trainNumber;
	}
	
	public String getTrainName() {
		return trainName;
	}
	
	public String getSource() {
		return source;
	}
	
	public String getDestination() {
		return destination;
	}
	
	public int getAvailableSeats() {
		return availableSeats;
	}
	public double getFare() {
		return fare;
	}
	
	public void bookSeat() {
		if (availableSeats>0) {
			availableSeats--;
		}
	}
	
	public void cancelSeat() {
		if(availableSeats<totalSeats) {
			availableSeats++;
		}
	}
	
	public void displayTrain() {
		System.out.println("Train Number:"+trainNumber);
		System.out.println("Train Name:"+trainName);
		System.out.println("Route:"+source+ "to "+destination );
		System.out.println("Available Seats:"+availableSeats);
		System.out.println("Fare Rs."+fare);
		System.out.println("------------------------------");
	}

}
