package actions;

import cards.DestinationCard;
import map.City;
import map.GameMap;
import map.GraphTraversal;
import map.Route;
import player.Player;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Utility class containing all scoring logic for the game.
 *
 * <p>Three scoring phases are handled:
 * <ol>
 *   <li><b>Mid-game</b> — {@link #scoreForRoute(int)} awards points when a route is claimed.</li>
 *   <li><b>End-of-game</b> — {@link #calculateDestinationScore(Player, GameMap)} adds points
 *       for completed destination tickets and deducts points for incomplete ones.</li>
 *   <li><b>Longest-route bonus</b> — {@link #applyLongestRouteBonus(List, GameMap)} awards
 *       10 bonus points to the player(s) with the longest continuous path.</li>
 * </ol>
 *
 * <p>All methods are static; this class is not intended to be instantiated.
 */
public class Scoring {

    // Points awarded per route length (index == distance) when a route is claimed.
    private static final int[] SCORE_TABLE = {0, 1, 2, 4, 7, 10, 15};

    /**
     * Returns the points earned for claiming a route of the given length, using the
     * standard scoring table (1→1, 2→2, 3→4, 4→7, 5→10, 6→15).
     *
     * @param distance the number of train car slots on the route (1–6)
     * @return the corresponding point value, or {@code 0} if {@code distance} is
     *         out of the table's range
     */
    public static int scoreForRoute(int distance) {
        if (distance < 0 || distance >= SCORE_TABLE.length) return 0;
        return SCORE_TABLE[distance];
    }

    /**
     * Calculates the net destination-ticket score for a player at end of game.
     *
     * <p>For each destination card in the player's hand, {@link GraphTraversal} checks
     * whether the two cities are connected by the player's claimed routes. Completed
     * tickets add their face value; incomplete tickets deduct it.
     *
     * @param player the player whose destination cards are evaluated
     * @param map    the game map used for connectivity checks
     * @return the net point delta (may be negative if many tickets are incomplete)
     */
    public static int calculateDestinationScore(Player player, GameMap map) {
        GraphTraversal traversal = new GraphTraversal(map, player);
        int total = 0;
        for (DestinationCard card : player.getDestCards()) {
            if (traversal.isConnected(card.getCity1(), card.getCity2())) {
                total += card.getPoints();
            } else {
                total -= card.getPoints();
            }
        }
        return total;
    }

    /**
     * Returns the player's final score: route points accumulated during the game
     * plus the net destination-ticket score.
     *
     * @param player the player to score
     * @param map    the game map used for destination-ticket connectivity checks
     * @return the player's total end-of-game score
     */
    public static int calculateFinalScore(Player player, GameMap map) {
        return player.getScore() + calculateDestinationScore(player, map);
    }

    /**
     * Awards 10 bonus points to every player who shares the longest continuous
     * path among all players.
     *
     * <p>Must be called exactly once, after all routes have been claimed and before
     * final scores are displayed.
     *
     * @param players all players in the game
     * @param map     the game map used to enumerate claimed routes
     */
    public static void applyLongestRouteBonus(List<Player> players, GameMap map) {
        int longest = 0;
        for (Player player : players) {
            int path = longestPath(player, map);
            if (path > longest) longest = path;
        }

        for (Player player : players) {
            if (longestPath(player, map) == longest) {
                player.updateScore(10);
            }
        }
    }

    /**
     * Returns the length (in train car segments) of the longest continuous path the
     * player has formed with their claimed routes, using DFS with backtracking.
     *
     * <p>Cities may be revisited but each route edge may only be traversed once per path.
     *
     * @param player the player whose routes are searched
     * @param map    the game map used to enumerate all routes
     * @return the maximum path length in segments
     */
    private static int longestPath(Player player, GameMap map) {
        List<Route> claimed = new ArrayList<>();
        for (Route route : map.getRoutes()) {
            if (route.isClaimed() && route.getPlayerClaim().equals(player)) {
                claimed.add(route);
            }
        }

        int longest = 0;
        Set<City> startCities = new HashSet<>();
        for (Route route : claimed) {
            startCities.add(route.getCityA());
            startCities.add(route.getCityB());
        }

        Set<Route> usedRoutes = new HashSet<>();
        for (City start : startCities) {
            int path = dfs(start, claimed, usedRoutes);
            if (path > longest) longest = path;
        }

        return longest;
    }

    /**
     * DFS helper that explores all routes reachable from {@code current}, accumulating
     * segment counts and backtracking after each branch.
     *
     * @param current    the city currently being visited
     * @param claimed    all routes claimed by the player
     * @param usedRoutes routes already on the current path (mutated in-place; restored on backtrack)
     * @return the longest path length reachable from {@code current}
     */
    private static int dfs(City current, List<Route> claimed, Set<Route> usedRoutes) {
        int longest = 0;

        for (Route route : claimed) {
            if (usedRoutes.contains(route)) continue;

            City next = null;
            if (route.getCityA().equals(current))       next = route.getCityB();
            else if (route.getCityB().equals(current))  next = route.getCityA();

            if (next != null) {
                usedRoutes.add(route);
                int path = route.getDistance() + dfs(next, claimed, usedRoutes);
                if (path > longest) longest = path;
                usedRoutes.remove(route); // backtrack
            }
        }

        return longest;
    }
}
