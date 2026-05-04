package cards;

import map.CityRepository;

import java.util.List;

/**
 * Provider interface for creating destination cards from a city repository.
 */
public interface DestinationCardProvider {
    /**
     * Creates destination cards from the provided repository.
     *
     * @param repo the city repository used to resolve destination endpoints
     * @return the list of destination cards
     */
    List<DestinationCard> create(CityRepository repo);
} 