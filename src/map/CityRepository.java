package map;

import java.util.HashMap;
import java.util.Map;

public class CityRepository {

    private static CityRepository instance;
    private Map<String, City> cities;

    private CityRepository() {
        this.cities = new HashMap<>();
        initializeCities();
    }

    public static CityRepository getInstance() {
        if (instance == null) {
            instance = new CityRepository();
        }
        return instance;
    }

    private void initializeCities() {
        addCity(new City("Hyde Park", 100, 100));
        addCity(new City("Baker Street", 200, 100));
        addCity(new City("King's Cross", 300, 100));
        addCity(new City("Brick Lane", 400, 100));
        addCity(new City("The Charterhouse", 500, 100));
        addCity(new City("British Museum", 600, 100));
        addCity(new City("Piccadilly Circus", 700, 100));
        addCity(new City("Covent Garden", 800, 100));
        addCity(new City("St Paul's", 900, 100));
        addCity(new City("Tower of London", 1000, 100));
        addCity(new City("Trafalgar Square", 1100, 100));
        addCity(new City("Globe Theatre", 1200, 100));
        addCity(new City("Buckingham Palace", 1300, 100));
        addCity(new City("Waterloo", 1400, 100));
        addCity(new City("Elephant & Castle", 1500, 100));
    }

    public void addCity(City city) {
        cities.put(city.getName(), city);
    }

    public City getCityByName(String name) {
        return cities.get(name);
    }

    public Map<String, City> getAllCities() {
        return cities;
    }
}
