package system.rental.car;

import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

import za.co.wethinkcode.model.Vehicle;
import za.co.wethinkcode.model.Customer;
import za.co.wethinkcode.model.Booking;

public abstract class RentalBranch {
    
    private String branchName;
    private Map<String, Vehicle> vehicles;
    private List<Booking> bookings;
    private Map<Customer, Vehicle> taken;
    private int bookingCounter;

    public RentalBranch(String name){
        this.branchName = name;
        this.vehicles = new HashMap<>();
        this.bookingCounter = 0;
        this.taken = new HashMap<>();
        this.bookings = new ArrayList<>();
    }

    public void addVehicle(Vehicle car){
        this.vehicles.put(car.model(), car);
    } 
    public Vehicle getVehicle(String model){
        if (this.vehicles.containsKey(model)){
            Vehicle vehicle = this.vehicles.get(model);
            return vehicle;
        } else{
            return null;
        }
    }
    public Booking createBooking(Customer customer, String model, int id){
        if (this.vehicles.containsKey(model) && this.vehicles.get(model).isAvailable()){
            Booking booking = new Booking(id, customer, this.vehicles.get(model), id);
            this.bookings.add(booking);
            bookingCounter++;
            return booking;
        } else {
            throw new NullPointerException();
        }
    }

    public Booking processNextBooking(){
        for (Booking booking : this.bookings){
            if (booking.getStatus() == Booking.BookingStatus.PENDING){
                booking.updateStatus(Booking.BookingStatus.INPROGRESS);
                processRental(booking);
                booking.updateStatus(Booking.BookingStatus.COMPLETED);
                this.bookings.remove(booking);
                bookingCounter--;
                return booking;
            }
        }
        throw new NullPointerException();
    }

    protected abstract void processRental(Booking booking);
}