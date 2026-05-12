package system.rental.car;

public class Booking {

    public enum BookingStatus{
        PENDING,
        INPROGRESS,
        COMPLETED,
        REJECTED
    }

    private int bookingId;
    private Customer customer;
    private Vehicle vehicle;
    private int days;
    BookingStatus bookingStatus;


    public Booking(int id, Customer customer, Vehicle car, int days){
        this.bookingId = id;
        this.customer = customer;
        this.vehicle = car;
        this.days = days;
        this.bookingStatus = BookingStatus.PENDING;
    }
    
    public int bookingId(){return this.bookingId;}
    public Customer customer(){return this.customer;}
    public Vehicle vehicle(){return this.vehicle;}
    public int days(){return this.days;}
    public int totalCost(){return (this.days) * ((int) this.vehicle.dailyRate());}
    public void updateStatus(BookingStatus status){this.bookingStatus = status;}
}