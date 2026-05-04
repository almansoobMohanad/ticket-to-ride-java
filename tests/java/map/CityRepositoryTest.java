package map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CityRepositoryTest {

    private CityRepository repo;
    private City london;
    private City paris;

    @BeforeEach
    void setUp() {
        london = new City("London", 0, 0);
        paris  = new City("Paris",  100, 100);
        repo   = new CityRepository(List.of(london, paris));
    }

    @Test
    void getCityByName_returnsCorrectCity() {
        assertEquals(london, repo.getCityByName("London"));
    }

    @Test
    void getCityByName_returnsNullForUnknownName() {
        assertNull(repo.getCityByName("Berlin"));
    }

    @Test
    void getCityByName_isCaseSensitive() {
        assertNull(repo.getCityByName("london")); // case must match exactly
    }

    @Test
    void getAllCities_sizeMatchesInput() {
        assertEquals(2, repo.getAllCities().size());
    }

    @Test
    void getAllCities_containsAllInputCities() {
        assertTrue(repo.getAllCities().containsValue(london));
        assertTrue(repo.getAllCities().containsValue(paris));
    }

    @Test
    void constructor_emptyList_producesEmptyRepo() {
        CityRepository empty = new CityRepository(List.of());
        assertTrue(empty.getAllCities().isEmpty());
    }

    @Test
    void getCityByName_returnsNullFromEmptyRepo() {
        CityRepository empty = new CityRepository(List.of());
        assertNull(empty.getCityByName("London"));
    }
}