package map;

import java.util.List;

/**
 * Concrete game map for the London-themed ticket-to-ride layout.
 */
public class LondonGameMap extends GameMap {

    /**
     * Initializes the London cities used in the game.
     *
     * @return the list of London cities
     */
    @Override
    protected List<City> initializeCities() {
        return List.of(
            new City("Hyde Park",          243, 520),
            new City("Baker Street",       179, 264),
            new City("King's Cross",       727, 180),
            new City("Brick Lane",         957, 240),
            new City("The Charterhouse",   832, 240),
            new City("British Museum",     525, 304),
            new City("Piccadilly Circus",  435, 424),
            new City("Covent Garden",      589, 384),
            new City("St Paul's",          870, 352),
            new City("Tower of London",    900, 424),
            new City("Trafalgar Square",   563, 464),
            new City("Globe Theatre",      883, 440),
            new City("Buckingham Palace",  384, 568),
            new City("Waterloo",           717, 496),
            new City("Elephant & Castle",  858, 592)
        );
    }

    /**
     * Initializes the London routes used in the game.
     *
     * @param repo the city repository used to resolve named cities
     * @return the list of London routes
     */
    @Override
    protected List<Route> initializeRoutes(CityRepository repo) {
        City hydePark         = repo.getCityByName("Hyde Park");
        City bakerStreet      = repo.getCityByName("Baker Street");
        City kingsCross       = repo.getCityByName("King's Cross");
        City brickLane        = repo.getCityByName("Brick Lane");
        City theCharterhouse  = repo.getCityByName("The Charterhouse");
        City britishMuseum    = repo.getCityByName("British Museum");
        City piccadillyCircus = repo.getCityByName("Piccadilly Circus");
        City coventGarden     = repo.getCityByName("Covent Garden");
        City stPauls          = repo.getCityByName("St Paul's");
        City towerOfLondon    = repo.getCityByName("Tower of London");
        City trafalgarSquare  = repo.getCityByName("Trafalgar Square");
        City globeTheatre     = repo.getCityByName("Globe Theatre");
        City buckinghamPalace = repo.getCityByName("Buckingham Palace");
        City waterloo         = repo.getCityByName("Waterloo");
        City elephantCastle   = repo.getCityByName("Elephant & Castle");

        return List.of(
            new Route(hydePark,         bakerStreet,      RouteColour.GREEN,  2),
            new Route(hydePark,         buckinghamPalace, RouteColour.GREY,   2),
            new Route(hydePark,         piccadillyCircus, RouteColour.RED,    2),

            new Route(bakerStreet,      kingsCross,       RouteColour.ORANGE, 3),
            new Route(bakerStreet,      britishMuseum,    RouteColour.BLUE,   2),
            new Route(bakerStreet,      piccadillyCircus, RouteColour.PINK,   2),

            new Route(kingsCross,       theCharterhouse,  RouteColour.YELLOW, 2),
            new Route(kingsCross,       brickLane,        RouteColour.RED,    3),

            new Route(theCharterhouse,  britishMuseum,    RouteColour.WHITE,  1),
            new Route(theCharterhouse,  stPauls,          RouteColour.GREEN,  2),
            new Route(theCharterhouse,  brickLane,        RouteColour.BLACK,  2),

            new Route(britishMuseum,    coventGarden,     RouteColour.YELLOW, 1),

            new Route(piccadillyCircus, coventGarden,     RouteColour.WHITE,  1),
            new Route(piccadillyCircus, trafalgarSquare,  RouteColour.BLACK,  1),

            new Route(coventGarden,     trafalgarSquare,  RouteColour.GREY,   1),
            new Route(coventGarden,     stPauls,          RouteColour.BLUE,   1),
            new Route(coventGarden,     globeTheatre,     RouteColour.RED,    2),

            new Route(stPauls,          towerOfLondon,    RouteColour.ORANGE, 2),
            new Route(stPauls,          globeTheatre,     RouteColour.WHITE,  2),

            new Route(towerOfLondon,    brickLane,        RouteColour.PINK,   2),
            new Route(towerOfLondon,    globeTheatre,     RouteColour.YELLOW, 2),

            new Route(trafalgarSquare,  buckinghamPalace, RouteColour.ORANGE, 2),
            new Route(trafalgarSquare,  waterloo,         RouteColour.BLUE,   2),

            new Route(waterloo,         globeTheatre,     RouteColour.GREEN,  2),
            new Route(waterloo,         elephantCastle,   RouteColour.PINK,   3),

            new Route(globeTheatre,     elephantCastle,   RouteColour.BLACK,  1)
        );
    }
}
