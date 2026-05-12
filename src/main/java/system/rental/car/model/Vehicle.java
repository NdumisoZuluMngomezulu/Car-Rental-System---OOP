package system.rental.car;

public class Vehicle {
    private String model;
    private double dailyRate;
    private boolean available;

    public Vehicle(String model, double rate){
        this.model = model;
        this.dailyRate = rate;
        this.available = true;
    }
    
    public String model(){return this.model;}
    public double dailyRate(){return this.dailyRate;}
    public boolean isAvailable(){return this.available;}

    public void setAvailable(boolean status){this.available = status;}
    public void updateDaily(double rate){
        if (rate < 0){throw new IllegalArgumentException();}
        this.dailyRate = rate;
    }

    @Override
    public String toString(){
        return "Ingredient name :" + this.model + "Ingredient quantity: " + this.dailyRate;
    }

}