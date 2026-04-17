package Cards;

import Map.City;

public class DestinationCard implements Card {
    private final City city1;
    private final City city2;
    private final int points;

    public DestinationCard(City city1, City city2, int points) {
        this.city1 = city1;
        this.city2 = city2;
        this.points = points;
    }

    public City getCity1() {
        return city1;
    }

    public City getCity2() {
        return city2;
    }

    public int getPoints() {
        return points;
    }

    @Override
    public String toString() {
        return city1 + " - " + city2 + " (" + points + " points)";
    }

    @Override
    public void getinformation() {
        System.out.println("Destination Cards.Card: " + city1 + " to " + city2 + " worth " + points + " points.");
    }
}
