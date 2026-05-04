package map;

import player.Player;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

/**
 * Performs graph traversal on the game map to determine player connectivity.
 * The traversal is restricted to routes claimed by the current player.
 */
public class GraphTraversal {
    private final GameMap gameMap;
    private final Player currentPlayer;

    /**
     * Constructs a traversal helper for the given map and player.
     *
     * @param gameMap the game map containing cities and routes
     * @param player the player whose claimed routes are considered connected
     */
    public GraphTraversal(GameMap gameMap, Player player) {
        this.gameMap = gameMap;
        this.currentPlayer = player;
    }

    /**
     * Determines whether two cities are connected by a path of routes claimed by the player.
     * Uses breadth-first search to explore claimed routes.
     *
     * @param startCity the starting city
     * @param targetCity the target city
     * @return true if a claimed path exists between the cities
     */
    public boolean isConnected(City startCity, City targetCity) {

        /*
        The idea of this method is to use BFS to traverse through the graph
        it fetches the routes from the game map and checks if the route is claimed by the current player
        and if it connects to the current city, if it does then it adds the neighboring city to the queue
        for further exploration. If we find the target city during this process, we return true. If we
        exhaust all possibilities without finding the target city, we return false.

        TLDR:
        instead of iterating the vertex, we iterate the route and check if vertex is its neighbor,
        if it is then we add it to the queue for further exploration.

        1. put start city in the queue and mark it as visited
        2. while the queue is not empty:
            a. dequeue the next city to explore
            b. for each route in the game map:
                i. if the route is claimed by the current player and connects to the current city:
                    - determine the neighboring city connected by this route
                    - if the neighboring city is the target city, return true
                    - if the neighboring city has not been visited, mark it as visited and enqueue it for further exploration
        3. if we exhaust all possibilities without finding the target city, return false
         */

        if (startCity.equals(targetCity)) {
            return true;
        }

        Queue<City> queue = new LinkedList<>();
        Set<City> visited = new HashSet<>();

        queue.add(startCity);
        visited.add(startCity);

        while (!queue.isEmpty()) {
            City currentCity = queue.poll(); // Dequeue the next city to explore

            for (Route route : gameMap.getRoutes()) { // Iterate through all routes in the game map
                // Check if the route is claimed by the current player and if it connects to the current city
                if (!route.isClaimed() || !route.getPlayerClaim().equals(currentPlayer)) {
                    continue;
                }

                // Determine the neighboring city connected by this route
                City neighbor = null;
                if (route.getCityA().equals(currentCity)) {
                    neighbor = route.getCityB();
                } else if (route.getCityB().equals(currentCity)) {
                    neighbor = route.getCityA();
                }

                // If the neighboring city is the target city, we have found a path
                if (neighbor != null) {
                    if (neighbor.equals(targetCity)) {
                        return true;
                    }
                    if (!visited.contains(neighbor)) {
                        visited.add(neighbor);
                        queue.add(neighbor);
                    }
                }
            }
        }

        return false;
    }
}
