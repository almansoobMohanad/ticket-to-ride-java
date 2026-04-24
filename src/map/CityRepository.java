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
        addCity(new City("Hyde Park", 243, 520));
        addCity(new City("Baker Street", 179, 264));
        addCity(new City("King's Cross", 727, 180));
        addCity(new City("Brick Lane", 957, 240));
        addCity(new City("The Charterhouse", 832, 240));
        addCity(new City("British Museum", 525, 304));
        addCity(new City("Piccadilly Circus", 435, 424));
        addCity(new City("Covent Garden", 589, 384));
        addCity(new City("St Paul's", 870, 352));
        addCity(new City("Tower of London", 900, 424));
        addCity(new City("Trafalgar Square", 563, 464));
        addCity(new City("Globe Theatre", 883, 440));
        addCity(new City("Buckingham Palace", 384, 568));
        addCity(new City("Waterloo", 717, 496));
        addCity(new City("Elephant & Castle", 858, 592));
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
