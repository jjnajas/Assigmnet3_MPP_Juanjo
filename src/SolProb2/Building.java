package SolProb2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Building {
    private double maintenanceCost;
    private List<Apartment> apartments = new ArrayList<>();

    public Building(double maintenanceCost) {
        if (maintenanceCost < 0) {
            throw new IllegalArgumentException("Maintenance cost cannot be negative.");
        }
        this.maintenanceCost = maintenanceCost;
    }

    public void addApartment(Apartment apartment) {
        if (apartment == null) {
            throw new IllegalArgumentException("Apartment cannot be null.");
        }
        apartments.add(apartment);
    }

    public List<Apartment> getApartments() {
        return Collections.unmodifiableList(apartments);
    }

    public double calcProfit() {
        double totalRent = 0.0;
        for (Apartment apt : apartments) {
            totalRent += apt.getRent();
        }
        return totalRent - maintenanceCost;
    }
}