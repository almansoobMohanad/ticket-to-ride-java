package cards;

import map.City;

public class DestinationDeck extends Deck<DestinationCard> {

    public DestinationDeck(int totalCardNum) {
        super(totalCardNum);
        initializeDeck();
    }

    private void initializeDeck() {
        addCard(new DestinationCard(new City("Hyde Park"),         new City("Tower of London"),    10));
        addCard(new DestinationCard(new City("Hyde Park"),         new City("Elephant & Castle"),  12));
        addCard(new DestinationCard(new City("Hyde Park"),         new City("Waterloo"),            6));
        addCard(new DestinationCard(new City("Baker Street"),      new City("Globe Theatre"),       8));
        addCard(new DestinationCard(new City("Baker Street"),      new City("Tower of London"),     8));
        addCard(new DestinationCard(new City("Baker Street"),      new City("Elephant & Castle"),  13));
        addCard(new DestinationCard(new City("King's Cross"),      new City("Waterloo"),            9));
        addCard(new DestinationCard(new City("King's Cross"),      new City("Elephant & Castle"),  12));
        addCard(new DestinationCard(new City("King's Cross"),      new City("Buckingham Palace"),   8));
        addCard(new DestinationCard(new City("Buckingham Palace"), new City("Brick Lane"),          10));
        addCard(new DestinationCard(new City("Buckingham Palace"), new City("Elephant & Castle"),  11));
        addCard(new DestinationCard(new City("Piccadilly Circus"), new City("Globe Theatre"),       6));
        addCard(new DestinationCard(new City("Piccadilly Circus"), new City("Tower of London"),     7));
        addCard(new DestinationCard(new City("Trafalgar Square"),  new City("Brick Lane"),          7));
        addCard(new DestinationCard(new City("British Museum"),    new City("Elephant & Castle"),   8));
    }
}