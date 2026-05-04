package map;

import java.util.ArrayList;
import java.util.List;

public abstract class GameMap {

    private final ArrayList<City> cities;
    private final ArrayList<Route> routes;
    private final CityRepository cityRepository;

    protected GameMap() {
        List<City> cityList  = initializeCities();
        this.cityRepository  = new CityRepository(cityList);
        this.cities          = new ArrayList<>(cityList);
        this.routes          = new ArrayList<>(initializeRoutes(cityRepository));
    }

    protected abstract List<City> initializeCities();

    protected abstract List<Route> initializeRoutes(CityRepository repo);

    public ArrayList<City> getCities()        { return cities; }
    public ArrayList<Route> getRoutes()       { return routes; }
    public CityRepository getCityRepository() { return cityRepository; }
}