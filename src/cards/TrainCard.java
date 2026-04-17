package cards;

public class TrainCard implements Card {
    private final CardType cardType;

    public TrainCard(CardType cardType) {
        this.cardType = cardType;
    }

    public CardType getCardType() {
        return cardType;
    }

    @Override
    public String toString() {
        return cardType.toString();
    }

    @Override
    public void getinformation() {
        System.out.println("Train Cards.Card: " + cardType);
    }
}
