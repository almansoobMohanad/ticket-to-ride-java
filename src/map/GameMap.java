package map;

import java.util.ArrayList;

public class GameMap {
    private ArrayList<Route> map;
    private ArrayList<City> cities;

    public GameMap() {
        this.map = new ArrayList<>();
        this.cities = new ArrayList<>();
        initializeRoutes();
    }

    public ArrayList<Route> getRoutes() {
        return map;
    }


    private void initializeRoutes() {
        City hydePark          = new City("Hyde Park" );
        City bakerStreet       = new City("Baker Street");
        City kingsCross        = new City("King's Cross");
        City brickLane         = new City("Brick Lane");
        City theCharterhouse   = new City("The Charterhouse");
        City britishMuseum     = new City("British Museum");
        City piccadillyCircus  = new City("Piccadilly Circus");
        City coventGarden      = new City("Covent Garden");
        City stPauls           = new City("St Paul's");
        City towerOfLondon     = new City("Tower of London");
        City trafalgarSquare   = new City("Trafalgar Square");
        City globeTheatre      = new City("Globe Theatre");
        City buckinghamPalace  = new City("Buckingham Palace");
        City waterloo          = new City("Waterloo");
        City elephantCastle    = new City("Elephant & Castle");

        cities.add(hydePark);
        cities.add(bakerStreet);
        cities.add(kingsCross);
        cities.add(brickLane);
        cities.add(theCharterhouse);
        cities.add(britishMuseum);
        cities.add(piccadillyCircus);
        cities.add(coventGarden);
        cities.add(stPauls);
        cities.add(towerOfLondon);
        cities.add(trafalgarSquare);
        cities.add(globeTheatre);
        cities.add(buckinghamPalace);
        cities.add(waterloo);
        cities.add(elephantCastle);

        // connections
        map.add(new Route(hydePark,         bakerStreet,      RouteColour.GREEN,  2));
        map.add(new Route(hydePark,         buckinghamPalace, RouteColour.GREY,   2));
        map.add(new Route(hydePark,         piccadillyCircus, RouteColour.RED,    2));

        map.add(new Route(bakerStreet,      kingsCross,       RouteColour.ORANGE, 3));
        map.add(new Route(bakerStreet,      britishMuseum,    RouteColour.BLUE,   2));
        map.add(new Route(bakerStreet,      piccadillyCircus, RouteColour.PINK,   2));

        map.add(new Route(kingsCross,       theCharterhouse,  RouteColour.YELLOW, 2));
        map.add(new Route(kingsCross,       brickLane,        RouteColour.RED,    3));

        map.add(new Route(theCharterhouse,  britishMuseum,    RouteColour.WHITE,  1));
        map.add(new Route(theCharterhouse,  stPauls,          RouteColour.GREEN,  2));
        map.add(new Route(theCharterhouse,  brickLane,        RouteColour.BLACK,  2));

        map.add(new Route(britishMuseum,    coventGarden,     RouteColour.YELLOW, 1));

        map.add(new Route(piccadillyCircus, coventGarden,     RouteColour.WHITE,  1));
        map.add(new Route(piccadillyCircus, trafalgarSquare,  RouteColour.BLACK,  1));

        map.add(new Route(coventGarden,     trafalgarSquare,  RouteColour.GREY,   1));
        map.add(new Route(coventGarden,     stPauls,          RouteColour.BLUE,   1));
        map.add(new Route(coventGarden,     globeTheatre,     RouteColour.RED,    2));

        map.add(new Route(stPauls,          towerOfLondon,    RouteColour.ORANGE, 2));
        map.add(new Route(stPauls,          globeTheatre,     RouteColour.WHITE,  2));

        map.add(new Route(towerOfLondon,    brickLane,        RouteColour.PINK,   2));
        map.add(new Route(towerOfLondon,    globeTheatre,     RouteColour.YELLOW, 2));

        map.add(new Route(trafalgarSquare,  buckinghamPalace, RouteColour.ORANGE, 2));
        map.add(new Route(trafalgarSquare,  waterloo,         RouteColour.BLUE,   2));

        map.add(new Route(waterloo,         globeTheatre,     RouteColour.GREEN,  2));
        map.add(new Route(waterloo,         elephantCastle,   RouteColour.PINK,   3));

        map.add(new Route(globeTheatre,     elephantCastle,   RouteColour.BLACK,  1));
    }

    public ArrayList<City> getCities() {
        return cities;
    }
}
