package Package_Manager;

public class Bus {
	int busNumber = 9999;
	String Route = "HSPtoBWP";
	int totalSeats = 30;
	int availableSeats = 30;
	int seatsBooked = 0;
	String driverName = "Ali";

	void showBusDetails() {
		System.out.println("Bus Number = " + busNumber + ", Route = " + Route + ", Total Seats = " + totalSeats
				+ ", Available Seats = " + availableSeats + ", Seats Booked = " + seatsBooked + ", Driver Name = "
				+ driverName);

	}

	void bookSeats(int seats) {
		if (seats <= availableSeats) {
			seatsBooked += seats;
			availableSeats -= seats;
			System.out.println("The Seats booked are : " + seats);

		} else {
			System.out.println("Not enough seats available to book " + seats + " seats.");

		}
	}

}
