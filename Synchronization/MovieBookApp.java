

class BookTheatreSeat
{
	int total_seats = 10;
	synchronized void bookSeat(int seats)
	{
		if(total_seats >= seats)
		{
			System.out.println(seats + "seats boooked successfully");
			total_seats = total_seats - seats;
			System.out.println("Seats left :"+ total_seats);
		}
		else
		{
			System.out.println("Soory  Seats cannot be booked");
			System.out.println("Seats left: "+total_seats);
		}

	}
}
public class MovieBookApp extends Thread
{
	static BookTheatreSeat b;
	int seats;
	public void run()
	{
		b.bookSeat(seats);

	}
	public static void main(String[] args)
	{
		b = new BookTheatreSeat();

		MovieBookApp deepak = new MovieBookApp();
		deepak.seats = 7;
		deepak.start();

		MovieBookApp amit = new MovieBookApp();
		amit.seats = 6;
		amit.start();

	}
}

