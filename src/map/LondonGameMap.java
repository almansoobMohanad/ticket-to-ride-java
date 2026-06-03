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
            new City("Regent's Park",       270, 120),
            new City("King's Cross",        510,  90),
            new City("Brick Lane",          870, 140),
            new City("The Charterhouse",    720, 150),
            new City("British Museum",      410, 250),
            new City("Piccadilly Circus",   260, 370),
            new City("Covent Garden",       440, 320),
            new City("St Paul's",           670, 270),
            new City("Tower of London",     820, 355),
            new City("Trafalgar Square",    360, 430),
            new City("Globe Theatre",       650, 400),
            new City("Buckingham Palace",   210, 530),
            new City("Big Ben",             400, 510),
            new City("Waterloo",            550, 400),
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
        City regentsPark      = repo.getCityByName("Regent's Park");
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
        City bigBen           = repo.getCityByName("Big Ben");
        City waterloo         = repo.getCityByName("Waterloo");
        City elephantCastle   = repo.getCityByName("Elephant & Castle");

        return List.of(
            // Baker Street
            new Route(bakerStreet,      hydePark,         RouteColour.BLACK,  4),
            new Route(bakerStreet,      regentsPark,      RouteColour.BLUE,   2),
            new Route(bakerStreet,      britishMuseum,    RouteColour.ORANGE, 4),
            new Route(bakerStreet,      piccadillyCircus, RouteColour.GREY,   4),

            // Big Ben
            new Route(bigBen,           buckinghamPalace, RouteColour.GREEN,  2),
            new Route(bigBen,           trafalgarSquare,  RouteColour.GREY,   1),
            new Route(bigBen,           waterloo,         RouteColour.BLUE,   1),
            new Route(bigBen,           elephantCastle,   RouteColour.YELLOW, 3),

            // Brick Lane
            new Route(brickLane,        theCharterhouse,  RouteColour.GREEN,  3),
            new Route(brickLane,        stPauls,          RouteColour.ORANGE, 3),
            new Route(brickLane,        towerOfLondon,    RouteColour.BLUE,   3),

            // British Museum
            new Route(britishMuseum,    regentsPark,      RouteColour.YELLOW, 3),
            new Route(britishMuseum,    kingsCross,       RouteColour.BLACK,  2),
            new Route(britishMuseum,    theCharterhouse,  RouteColour.BLUE,   4),
            new Route(britishMuseum,    coventGarden,     RouteColour.GREY,   1),
            new Route(britishMuseum,    piccadillyCircus, RouteColour.GREY,   2),

            // Buckingham Palace
            new Route(buckinghamPalace, hydePark,         RouteColour.ORANGE, 1),
            new Route(buckinghamPalace, piccadillyCircus, RouteColour.PINK,   2),
            new Route(buckinghamPalace, trafalgarSquare,  RouteColour.GREY,   3),

            // Covent Garden
            new Route(coventGarden,     piccadillyCircus, RouteColour.GREEN,  1),
            new Route(coventGarden,     stPauls,          RouteColour.GREY,   3),
            new Route(coventGarden,     trafalgarSquare,  RouteColour.PINK,   1),

            // Elephant & Castle
            new Route(elephantCastle,   waterloo,         RouteColour.ORANGE,   2),
            new Route(elephantCastle,   globeTheatre,     RouteColour.GREEN,  3),
            new Route(elephantCastle,   towerOfLondon,    RouteColour.BLACK,   4),

            // Globe Theatre
            new Route(globeTheatre,     stPauls,          RouteColour.GREY,   1),
            new Route(globeTheatre,     towerOfLondon,    RouteColour.GREY,   3),
            new Route(globeTheatre,     waterloo,         RouteColour.PINK,   2),

            // Hyde Park
            new Route(hydePark,         piccadillyCircus, RouteColour.GREY,   2),

            // King's Cross
            new Route(kingsCross,       regentsPark,      RouteColour.GREEN,  3),
            new Route(kingsCross,       theCharterhouse,  RouteColour.PINK,   3),

            // Piccadilly Circus
            new Route(piccadillyCircus, trafalgarSquare,  RouteColour.BLUE,   1),

            // St Paul's
            new Route(stPauls,          theCharterhouse,  RouteColour.BLACK,  1),
            new Route(stPauls,          towerOfLondon,    RouteColour.YELLOW, 3),

            // Trafalgar Square
            new Route(trafalgarSquare,  waterloo,         RouteColour.GREY,   2),

            // Thames Ferries (cross the river; each requires 1 Locomotive for the water space)
            new Route(bigBen,          globeTheatre,    RouteColour.YELLOW, 3, 1),
            new Route(trafalgarSquare, britishMuseum,    RouteColour.BLUE,   3, 2),
            new Route(waterloo,        coventGarden,    RouteColour.GREEN,  2, 1)
        );
    }
}