public class Player {
    private String name;
    private int trainCars;
    private static final int INITIAL_TRAIN_CARS = 45;

    public Player(String name) {
        this.name = name;
        this.trainCars = INITIAL_TRAIN_CARS;
    }

    public String getName() {
        return name;
    }

    public int getTrainCars() {
        return trainCars;
    }

    public boolean canClaimRoute(Route route) {
        return trainCars >= route.getLength() && !route.isClaimed();
    }

    public void claimRoute(Route route) {
        if (canClaimRoute(route)) {
            trainCars -= route.getLength();
            route.claim();
        }
    }
}
