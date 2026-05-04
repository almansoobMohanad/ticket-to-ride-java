package map;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Repository for resolving cities by name.
 * The repository stores cities keyed by their unique names.
 */
public class CityRepository {

    private final Map<String, City> cities;

    /**
     * Constructs a city repository from a list of cities.
     *
     * @param cityList the list of cities to index by name
     */
    public CityRepository(List<City> cityList) {
        this.cities = new HashMap<>();
        for (City city : cityList) {
            cities.put(city.getName(), city);
        }
    }

    /**
     * Returns the city instance for the specified name.
     *
     * @param name the name of the city to look up
     * @return the matching city, or null if no city exists with that name
     */
    public City getCityByName(String name) {
        return cities.get(name);
    }

    /**
     * Returns all cities in the repository.
     *
     * @return a map of city names to city instances
     */
    public Map<String, City> getAllCities() {
        return cities;
    }
}