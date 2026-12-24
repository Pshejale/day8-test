
import java.util.Objects;

// B1. Customer
class Customer {
    private final String name;
    private final String phone;

    public Customer(String name, String phone) {
        if (phone == null || phone.length() != 10) {
            throw new IllegalArgumentException(
                    "Phone must have 10 digits");
        }

        this.name = name;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Customer)) {
            return false;
        }

        Customer other = (Customer) obj;
        return phone.equals(other.phone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(phone);
    }
}

// B2. Abstract Ticket class
abstract class Ticket {
    private final int seatNumber;
    private final Customer customer;

    public Ticket(int seatNumber, Customer customer) {
        this.seatNumber = seatNumber;
        this.customer = customer;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public abstract double price();

    public abstract String type();

    @Override
    public String toString() {
        return "Seat " + seatNumber
                + " | " + type()
                + " | Rs " + price()
                + " | " + customer.getName();
    }
}

// Regular Ticket
class RegularTicket extends Ticket {

    public RegularTicket(int seatNumber, Customer customer) {
        super(seatNumber, customer);
    }

    @Override
    public double price() {
        return 150.0;
    }

    @Override
    public String type() {
        return "Regular";
    }
}

// Premium Ticket
class PremiumTicket extends Ticket {

    public PremiumTicket(int seatNumber, Customer customer) {
        super(seatNumber, customer);
    }

    @Override
    public double price() {
        return 250.0;
    }

    @Override
    public String type() {
        return "Premium";
    }
}

// Recliner Ticket
class ReclinerTicket extends Ticket {

    public ReclinerTicket(int seatNumber, Customer customer) {
        super(seatNumber, customer);
    }

    @Override
    public double price() {
        return 400.0;
    }

    @Override
    public String type() {
        return "Recliner";
    }
}

// B3. Discountable interface
interface Discountable {

    double discountPercent();

    default double applyDiscount(double price) {
        return price - (price * discountPercent() / 100);
    }
}

// Student Ticket
class StudentTicket extends RegularTicket
        implements Discountable {

    public StudentTicket(int seatNumber, Customer customer) {
        super(seatNumber, customer);
    }

    @Override
    public double discountPercent() {
        return 20.0;
    }

    @Override
    public double price() {
        return applyDiscount(super.price());
    }

    @Override
    public String type() {
        return "Student";
    }
}

// B4. Checked exception
class SeatAlreadyBookedException extends Exception {

    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}

// Unchecked exception
class InvalidSeatException extends RuntimeException {

    public InvalidSeatException(String message) {
        super(message);
    }
}

// Show class
class Show {
    private final String name;
    private Ticket[] seats = new Ticket[10];

    public Show(String name) {
        this.name = name;
    }

    public void book(Ticket t)
            throws SeatAlreadyBookedException {

        int seatNumber = t.getSeatNumber();

        if (seatNumber < 1 || seatNumber > 10) {
            throw new InvalidSeatException(
                    "Seat " + seatNumber + " does not exist");
        }

        int index = seatNumber - 1;

        if (seats[index] != null) {
            throw new SeatAlreadyBookedException(
                    "Seat " + seatNumber + " is already booked");
        }

        seats[index] = t;

        System.out.println("Booked: " + t);
    }

    public int availableSeats() {
        int count = 0;

        for (Ticket t : seats) {
            if (t == null) {
                count++;
            }
        }

        return count;
    }

    public double totalCollection() {
        double total = 0.0;

        for (Ticket t : seats) {
            if (t != null) {
                total += t.price();
            }
        }

        return total;
    }

    public int ticketsFor(Customer c) {
        int count = 0;

        for (Ticket t : seats) {
            if (t != null && t.getCustomer().equals(c)) {
                count++;
            }
        }

        return count;
    }
}

// B5. Main class provided in the PDF
public class BookingApp {

    static void tryBooking(Show show, Ticket t) {
        try {
            show.book(t);
        } catch (SeatAlreadyBookedException | InvalidSeatException e) {
            System.out.println("Booking failed: " + e.getMessage());
        } finally {
            System.out.println("Seats left: " + show.availableSeats());
        }
    }

    public static void main(String[] args) {

        Customer asha = new Customer("Asha", "9876500001");
        Customer ashaAgain = new Customer("Asha", "9876500001");
        Customer ravi = new Customer("Ravi", "9876500002");
        Customer meena = new Customer("Meena", "9876500003");

        System.out.println("asha == ashaAgain: " + (asha == ashaAgain));
        System.out.println("asha.equals(ashaAgain): " + asha.equals(ashaAgain));

        Show show = new Show("Night Show");

        tryBooking(show, new RegularTicket(1, ravi));
        tryBooking(show, new PremiumTicket(2, asha));
        tryBooking(show, new ReclinerTicket(3, ashaAgain));
        tryBooking(show, new StudentTicket(4, meena));
        tryBooking(show, new PremiumTicket(2, meena));
        tryBooking(show, new RegularTicket(15, ravi));

        System.out.println("Total collection: Rs " + show.totalCollection());

        System.out.println("Asha's tickets: "
                + show.ticketsFor(new Customer("Asha", "9876500001")));

        try {
            new Customer("Ravi", "12345");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid customer: " + e.getMessage());
        }
    }
}
