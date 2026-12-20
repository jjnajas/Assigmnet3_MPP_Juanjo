package SolProb2;

public class Apartment {
    private double rent;

    public Apartment(double rent) {
        if (rent < 0) {
            throw new IllegalArgumentException("Rent cannot be negative.");
        }
        this.rent = rent;
    }

    public double getRent() {
        return rent;
    }
}