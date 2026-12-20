package SolProb3;


import java.util.ArrayList;
import java.util.List;

public class Admin {

    public static double computeTotalRent(Property[] properties) {

        double totalRent = 0;

        for (Property p : properties) {
            totalRent += p.computeRent();
        }

        return totalRent;
    }


    public static List<Property> listPropertiesInCity(
            Property[] properties, String city) {

        List<Property> result = new ArrayList<>();

        for (Property p : properties) {

            if (p.getAddress().getCity().equalsIgnoreCase(city)) {
                result.add(p);
            }
        }

        return result;
    }
}
