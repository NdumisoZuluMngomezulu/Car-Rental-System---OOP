package system.rental.car;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    
    private String name;
    private String license;
    private List<Booking> bookings = new ArrayList<>(); 

    public Customer(String name ,String license){
        this.name = name;
        this.license = license;
        this.bookings = new ArrayList<>();
    }

    public String name(){return name;}

    public String licenseNumber(){return this.license;}  
      
    public List<Booking> bookings(){
        List<Booking> books = new ArrayList<>(this.bookings);
        return books;
    }

    public void addBooking(Booking booking){
        this.bookings.add(booking);
    }
    
}