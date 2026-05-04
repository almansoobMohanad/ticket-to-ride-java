package map;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CityRepository {

    private final Map<String, City> cities;

    public CityRepository(List<City> cityList) {
        this.cities = new HashMap<>();
        for (City city : cityList) {
            cities.put(city.getName(), city);
        }
    }

    public City getCityByName(String name) {
        return cities.get(name);
    }

    public Map<String, City> getAllCities() {
        return cities;
    }
}