package semester1.practice13;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Task_12 {

    public static ArrayList<String> findCitiesByCountry(
            HashMap<String, String> map, String targetCountry) {

        ArrayList<String> cities = new ArrayList<>();

        for (Map.Entry<String, String> entry : map.entrySet()) {

            if (entry.getValue().equals(targetCountry)) {
                cities.add(entry.getKey());
            }
        }

        return cities;
    }

    public static void main(String[] args) {

        HashMap<String, String> countryByCity = new HashMap<>();

        countryByCity.put("Київ", "Україна");
        countryByCity.put("Львів", "Україна");
        countryByCity.put("Варшава", "Польща");
        countryByCity.put("Краків", "Польща");
        countryByCity.put("Берлін", "Німеччина");

        System.out.println("Міста України: "
                + findCitiesByCountry(countryByCity, "Україна"));

        System.out.println("Міста Польщі: "
                + findCitiesByCountry(countryByCity, "Польща"));
    }
}
