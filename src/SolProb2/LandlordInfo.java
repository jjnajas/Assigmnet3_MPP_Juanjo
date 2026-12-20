package SolProb2;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LandlordInfo {
    private List<Building> buildings = new ArrayList<>();

    public void addBuilding(Building building) {
        if (building == null) {
            throw new IllegalArgumentException("Building cannot be null.");
        }
        buildings.add(building);
    }

    public List<Building> getBuildings() {
        return Collections.unmodifiableList(buildings);
    }

    public double calcProfits() {
        double totalProfit = 0.0;
        for (Building b : buildings) {
            totalProfit += b.calcProfit();
        }
        return totalProfit;
    }
}