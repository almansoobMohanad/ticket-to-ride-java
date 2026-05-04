package cards;

import map.City;
import map.CityRepository;

import java.util.List;

/**
 * Destination card provider for the London game map.
 * It creates the hard-coded London destination tickets from the repository.
 */
public class LondonDestinationCards implements DestinationCardProvider {

    /**
     * Creates the set of London destination cards using the provided city repository.
     *
     * @param repo the repository used to resolve city names to city instances
     * @return the list of predefined London destination cards
     */
    @Override
    public List<DestinationCard> create(CityRepository repo) {
        City hydePark         = repo.getCityByName("Hyde Park");
        City bakerStreet      = repo.getCityByName("Baker Street");
        City kingsCross       = repo.getCityByName("King's Cross");
        City brickLane = repo.getCityByName("Brick Lane");
        City britishMuseum    = repo.getCityByName("British Museum");
        City piccadillyCircus = repo.getCityByName("Piccadilly Circus");
        City towerOfLondon    = repo.getCityByName("Tower of London");
        City trafalgarSquare  = repo.getCityByName("Trafalgar Square");
        City globeTheatre     = repo.getCityByName("Globe Theatre");
        City buckinghamPalace = repo.getCityByName("Buckingham Palace");
        City waterloo         = repo.getCityByName("Waterloo");
        City elephantCastle   = repo.getCityByName("Elephant & Castle");

        return List.of(
            new DestinationCard(hydePark,         towerOfLondon,    10),
            new DestinationCard(hydePark,         elephantCastle,   12),
            new DestinationCard(hydePark,         waterloo,          6),
            new DestinationCard(bakerStreet,      globeTheatre,      8),
            new DestinationCard(bakerStreet,      towerOfLondon,     8),
            new DestinationCard(bakerStreet,      elephantCastle,   13),
            new DestinationCard(kingsCross,       waterloo,          9),
            new DestinationCard(kingsCross,       elephantCastle,   12),
            new DestinationCard(kingsCross,       buckinghamPalace,  8),
            new DestinationCard(buckinghamPalace, brickLane,        10),
            new DestinationCard(buckinghamPalace, elephantCastle,   11),
            new DestinationCard(piccadillyCircus, globeTheatre,      6),
            new DestinationCard(piccadillyCircus, towerOfLondon,     7),
            new DestinationCard(trafalgarSquare,  brickLane,         7),
            new DestinationCard(britishMuseum,    elephantCastle,    8)
        );
    }
} 