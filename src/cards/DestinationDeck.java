package cards;

import map.City;
import map.CityRepository;

public class DestinationDeck extends Deck<DestinationCard> {

    public DestinationDeck(int totalCardNum) {
        super(totalCardNum);
        initializeDeck();
        shuffleDeck();
    }

    private void initializeDeck() {
        CityRepository cityRepo = CityRepository.getInstance();
        City hydePark          = cityRepo.getCityByName("Hyde Park");
        City bakerStreet       = cityRepo.getCityByName("Baker Street");
        City kingsCross        = cityRepo.getCityByName("King's Cross");
        City brickLane         = cityRepo.getCityByName("Brick Lane");
        City britishMuseum     = cityRepo.getCityByName("British Museum");
        City piccadillyCircus  = cityRepo.getCityByName("Piccadilly Circus");
        City towerOfLondon     = cityRepo.getCityByName("Tower of London");
        City trafalgarSquare   = cityRepo.getCityByName("Trafalgar Square");
        City globeTheatre      = cityRepo.getCityByName("Globe Theatre");
        City buckinghamPalace  = cityRepo.getCityByName("Buckingham Palace");
        City waterloo          = cityRepo.getCityByName("Waterloo");
        City elephantCastle    = cityRepo.getCityByName("Elephant & Castle");

        addCard(new DestinationCard(hydePark,          towerOfLondon,     10));
        addCard(new DestinationCard(hydePark,          elephantCastle,    12));
        addCard(new DestinationCard(hydePark,          waterloo,           6));
        addCard(new DestinationCard(bakerStreet,       globeTheatre,       8));
        addCard(new DestinationCard(bakerStreet,       towerOfLondon,      8));
        addCard(new DestinationCard(bakerStreet,       elephantCastle,    13));
        addCard(new DestinationCard(kingsCross,        waterloo,           9));
        addCard(new DestinationCard(kingsCross,        elephantCastle,    12));
        addCard(new DestinationCard(kingsCross,        buckinghamPalace,   8));
        addCard(new DestinationCard(buckinghamPalace,  brickLane,         10));
        addCard(new DestinationCard(buckinghamPalace,  elephantCastle,    11));
        addCard(new DestinationCard(piccadillyCircus,  globeTheatre,       6));
        addCard(new DestinationCard(piccadillyCircus,  towerOfLondon,      7));
        addCard(new DestinationCard(trafalgarSquare,   brickLane,          7));
        addCard(new DestinationCard(britishMuseum,     elephantCastle,     8));
    }
}