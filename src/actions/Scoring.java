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
 * Handles all scoring logic for the game.
 *
 * During the game: scoreForRoute() returns points for claiming a route.
 * End of game:     calculateFinalScore() adds/deducts destination ticket points
 *                  based on whether the player has connected the two cities.
 */
public class Scoring {

    // Points awarded per route length when a route is claimed
    private static final int[] SCORE_TABLE = {0, 1, 2, 4, 7, 10, 15};

    /**
     * Returns points earned for claiming a route of the given distance.
     */
    public static int scoreForRoute(int distance) {
        if (distance < 0 || distance >= SCORE_TABLE.length) return 0;
        return SCORE_TABLE[distance];
    }

    /**
     * Calculates the destination ticket score for a player at end of game.
     * Uses GraphTraversal to check if the two cities on each ticket are connected by routes the player has claimed.
     * Adds points for completed tickets, deducts for incomplete ones.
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
     * Returns the player's final score
     */
    public static int calculateFinalScore(Player player, GameMap map) {
        return player.getScore() + calculateDestinationScore(player, map);
    }

    /**
     * Awards 10 bonus points to the player with the longest continuous path
     * Call this once at end of game before displaying final scores.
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
     * Finds the longest continuous path for a player using DFS with backtracking.
     * Tracks used routes only so cities can be revisited but routes cannot.
     */
    private static int longestPath(Player player, GameMap map) {
        List<Route> claimed = new ArrayList<>();
        for (Route route : map.getRoutes()) {
            if (route.isClaimed() && route.get_player_claim().equals(player)) {
                claimed.add(route);
            }
        }

        int longest = 0;
        Set<City> startCities = new HashSet<>();
        for (Route route : claimed) {
            startCities.add(route.getC_start());
            startCities.add(route.getC_stop());
        }

        Set<Route> usedRoutes = new HashSet<>();
        for (City start : startCities) {
            int path = dfs(start, claimed, usedRoutes);
            if (path > longest) longest = path;
        }

        return longest;
    }

    /**
     * DFS helper — explores all routes from current city, backtracks after each branch.
     */
    private static int dfs(City current, List<Route> claimed, Set<Route> usedRoutes) {
        int longest = 0;

        for (Route route : claimed) {
            if (usedRoutes.contains(route)) continue;

            City next = null;
            if (route.getC_start().equals(current))     next = route.getC_stop();
            else if (route.getC_stop().equals(current)) next = route.getC_start();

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
