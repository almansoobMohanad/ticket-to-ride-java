package map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LondonGameMapTest {

    private static final int EXPECTED_CITY_COUNT  = 17;
    private static final int EXPECTED_ROUTE_COUNT = 43;

    private LondonGameMap map;

    @BeforeEach
    void setUp() {
        map = new LondonGameMap();
    }

    @Test
    void getCities_returns17Cities() {
        assertEquals(EXPECTED_CITY_COUNT, map.getCities().size());
    }

    @Test
    void getRoutes_returns43Routes() {
        assertEquals(EXPECTED_ROUTE_COUNT, map.getRoutes().size());
    }

    @Test
    void getCityRepository_containsAllCities() {
        CityRepository repo = map.getCityRepository();
        for (City city : map.getCities()) {
            assertNotNull(repo.getCityByName(city.getName()),
                "CityRepository missing: " + city.getName());
        }
    }

    @Test
    void getCityRepository_allExpectedLandmarksPresent() {
        CityRepository repo = map.getCityRepository();
        List<String> expectedNames = List.of(
            "Hyde Park", "Baker Street", "Regent's Park", "King's Cross", "Brick Lane",
            "The Charterhouse", "British Museum", "Piccadilly Circus",
            "Covent Garden", "St Paul's", "Tower of London",
            "Trafalgar Square", "Globe Theatre", "Buckingham Palace",
            "Big Ben", "Waterloo", "Elephant & Castle"
        );
        for (String name : expectedNames) {
            assertNotNull(repo.getCityByName(name), "Missing city: " + name);
        }
    }

    @Test
    void getRoutes_allRoutesHaveValidEndpoints() {
        CityRepository repo = map.getCityRepository();
        for (Route route : map.getRoutes()) {
            assertNotNull(route.getCityA(), "Route has null cityA");
            assertNotNull(route.getCityB(), "Route has null cityB");
            assertNotNull(repo.getCityByName(route.getCityA().getName()),
                "Route cityA not in repo: " + route.getCityA().getName());
            assertNotNull(repo.getCityByName(route.getCityB().getName()),
                "Route cityB not in repo: " + route.getCityB().getName());
        }
    }

    @Test
    void getRoutes_allRoutesHavePositiveDistance() {
        for (Route route : map.getRoutes()) {
            assertTrue(route.getDistance() > 0,
                "Route between " + route.getCityA().getName() +
                " and " + route.getCityB().getName() + " has non-positive distance");
        }
    }

    @Test
    void getCities_returnsNonEmptyList() {
        assertFalse(map.getCities().isEmpty());
    }

    @Test
    void getRoutes_returnsNonEmptyList() {
        assertFalse(map.getRoutes().isEmpty());
    }
}