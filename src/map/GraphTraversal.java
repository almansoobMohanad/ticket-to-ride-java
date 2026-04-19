package map;

import player.Player;

public class GraphTraversal {
    private GameMap gameMap;
    private Player currentPlayer;

    public GraphTraversal(GameMap gameMap, Player player) {
        this.gameMap = gameMap;
        this.currentPlayer = player;
    }
    /*
    function isConnected(map, startCity, targetCity):
        if startCity == targetCity:
            return true

        create empty queue
        create empty visited set

        add startCity to queue
        add startCity to visited

        while queue is not empty:
            currentCity = queue.remove()

            for each route in map.getRoutes():
                if route is not claimed:
                    continue

                if route.start == currentCity:
                    neighbor = route.stop
                else if route.stop == currentCity:
                    neighbor = route.start
                else:
                    continue

                if neighbor == targetCity:
                    return true

                if neighbor not in visited:
                    add neighbor to visited
                    add neighbor to queue

        return false
     */
}
