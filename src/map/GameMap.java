package map;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a game map containing cities, routes, and a city repository.
 * Concrete subclasses define the specific map layout and available routes.
 */
public abstract class GameMap {

    private final ArrayList<City> cities;
    private final ArrayList<Route> routes;
    private final CityRepository cityRepository;

    /**
     * Constructs a game map by initializing cities and routes.
     */
    protected GameMap() {
        List<City> cityList  = initializeCities();
        this.cityRepository  = new CityRepository(cityList);
        this.cities          = new ArrayList<>(cityList);
        this.routes          = new ArrayList<>(initializeRoutes(cityRepository));
    }

    /**
     * Returns the list of cities for the concrete map.
     *
     * @return the initialized city list
     */
    protected abstract List<City> initializeCities();

    /**
     * Returns the list of routes for the concrete map.
     *
     * @param repo the city repository for resolving named cities
     * @return the initialized route list
     */
    protected abstract List<Route> initializeRoutes(CityRepository repo);

    /**
     * Returns the cities on this map.
     *
     * @return the list of cities
     */
    public ArrayList<City> getCities()        { return cities; }

    /**
     * Returns the routes on this map.
     *
     * @return the list of routes
     */
    public ArrayList<Route> getRoutes()       { return routes; }

    /**
     * Returns the repository used to resolve cities by name.
     *
     * @return the city repository
     */
    public CityRepository getCityRepository() { return cityRepository; }
}