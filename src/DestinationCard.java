public class DestinationCard implements Card {
    private final String city1;
    private final String city2;
    private final int points;

    public DestinationCard(String city1, String city2, int points) {
        this.city1 = city1;
        this.city2 = city2;
        this.points = points;
    }

    public String getCity1() {
        return city1;
    }

    public String getCity2() {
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
        System.out.println("Destination Card: " + city1 + " to " + city2 + " worth " + points + " points.");
    }
}
