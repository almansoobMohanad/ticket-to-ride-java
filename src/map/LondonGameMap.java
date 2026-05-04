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
            new City("Hyde Park",           110, 450),
            new City("Baker Street",         90, 190),
            new City("King's Cross",        510,  90),
            new City("Brick Lane",          870, 140),
            new City("The Charterhouse",    720, 150),
            new City("British Museum",      410, 250),
            new City("Piccadilly Circus",   260, 370),
            new City("Covent Garden",       440, 320),
            new City("St Paul's",           670, 270),
            new City("Tower of London",     820, 355),
            new City("Trafalgar Square",    360, 430),
            new City("Globe Theatre",       780, 400),
            new City("Buckingham Palace",   210, 530),
            new City("Waterloo",            550, 460),
            new City("Elephant & Castle",   750, 530)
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
            new Route(hydePark,         piccadillyCircus, RouteColour.BLUE,   2),

            new Route(bakerStreet,      kingsCross,       RouteColour.ORANGE, 3),
            new Route(bakerStreet,      britishMuseum,    RouteColour.BLUE,   2),
            new Route(bakerStreet,      piccadillyCircus, RouteColour.PINK,   2),

            new Route(kingsCross,       theCharterhouse,  RouteColour.YELLOW, 2),
            new Route(kingsCross,       brickLane,        RouteColour.YELLOW, 3),

            new Route(theCharterhouse,  britishMuseum,    RouteColour.ORANGE, 1),
            new Route(theCharterhouse,  stPauls,          RouteColour.GREEN,  2),
            new Route(theCharterhouse,  brickLane,        RouteColour.BLACK,  2),

            new Route(britishMuseum,    coventGarden,     RouteColour.YELLOW, 1),

            new Route(piccadillyCircus, coventGarden,     RouteColour.GREY,   1),
            new Route(piccadillyCircus, trafalgarSquare,  RouteColour.BLACK,  1),

            new Route(coventGarden,     trafalgarSquare,  RouteColour.GREY,   1),
            new Route(coventGarden,     stPauls,          RouteColour.BLUE,   1),
            new Route(coventGarden,     globeTheatre,     RouteColour.BLACK,  2),

            new Route(stPauls,          towerOfLondon,    RouteColour.ORANGE, 2),
            new Route(stPauls,          globeTheatre,     RouteColour.PINK,   2),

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
