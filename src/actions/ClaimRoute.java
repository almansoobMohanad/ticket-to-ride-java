package actions;

import cards.CardType;
import cards.TrainCard;
import map.Route;
import map.RouteColour;
import player.Player;

import java.util.ArrayList;

public class ClaimRoute extends Action {

    private Player player;
    private Route route;

    // Points per route length: distance 1=1pt, 2=2pt, 3=4pt, 4=7pt, 5=10pt, 6=15pt
    private static final int[] SCORE_TABLE = {0, 1, 2, 4, 7, 10, 15};

    public ClaimRoute(Player player, Route route) {
        this.player = player;
        this.route = route;
    }

    // Check route is not taken and player has enough cards
    @Override
    public void validate() throws Exception {
        if (route.isClaimed()) {
            throw new Exception("Route is already claimed.");
        }
        if (!playerHasEnoughCards()) {
            throw new Exception("Player does not have enough matching Train Car cards to claim this route.");
        }
    }

    // Remove cards, place train pieces, mark route as claimed, add score
    @Override
    public void execute() throws Exception {
        validate();

        removeUsedCards();
        player.updateTrainCarPieces(route.getDistance());
        route.claim(player);
        player.updateScore(SCORE_TABLE[route.getDistance()]);
    }

    @Override
    public Player getPlayer() {
        return player;
    }

    // Count matching colour cards and locomotives to see if player can claim the route
    private boolean playerHasEnoughCards() {
        int distance = route.getDistance();
        RouteColour routeColour = route.getColour();
        ArrayList<TrainCard> hand = player.getTrainCards();

        int locomotiveCount = 0;
        int matchingColourCount = 0;

        for (TrainCard card : hand) {
            if (card.getCardType() == CardType.LOCOMOTIVE) {
                locomotiveCount++;
            } else if (matchesColour(card.getCardType(), routeColour)) {
                matchingColourCount++;
            }
        }

        // Grey routes: use the colour the player has the most of
        if (routeColour == RouteColour.GREY) {
            return (getBestColourCount(hand) + locomotiveCount) >= distance;
        }

        return (matchingColourCount + locomotiveCount) >= distance;
    }

    // Remove the cards used to claim the route from the player's hand
    // Colour cards are spent first, then locomotives fill the rest
    private void removeUsedCards() {
        int distance = route.getDistance();
        RouteColour routeColour = route.getColour();
        ArrayList<TrainCard> hand = player.getTrainCards();

        ArrayList<TrainCard> toRemove = new ArrayList<>();
        int needed = distance;

        if (routeColour == RouteColour.GREY) {
            CardType bestColour = getBestColourType(hand);
            for (TrainCard card : hand) {
                if (needed == 0) break;
                if (card.getCardType() == bestColour) {
                    toRemove.add(card);
                    needed--;
                }
            }
        } else {
            for (TrainCard card : hand) {
                if (needed == 0) break;
                if (matchesColour(card.getCardType(), routeColour)) {
                    toRemove.add(card);
                    needed--;
                }
            }
        }

        // Top up with locomotives if not enough colour cards
        for (TrainCard card : hand) {
            if (needed == 0) break;
            if (card.getCardType() == CardType.LOCOMOTIVE && !toRemove.contains(card)) {
                toRemove.add(card);
                needed--;
            }
        }

        for (TrainCard card : toRemove) {
            player.removeTrainCard(card);
        }
    }

    // Check if a card colour matches the route colour
    private boolean matchesColour(CardType cardType, RouteColour routeColour) {
        return cardType.name().equals(routeColour.name());
    }

    // Find how many cards the player has of their most common colour
    private int getBestColourCount(ArrayList<TrainCard> hand) {
        int[] counts = new int[CardType.values().length];
        for (TrainCard card : hand) {
            if (card.getCardType() != CardType.LOCOMOTIVE) {
                counts[card.getCardType().ordinal()]++;
            }
        }
        int best = 0;
        for (int count : counts) {
            if (count > best) best = count;
        }
        return best;
    }

    // Find which colour the player has the most of (used for grey routes)
    private CardType getBestColourType(ArrayList<TrainCard> hand) {
        int[] counts = new int[CardType.values().length];
        for (TrainCard card : hand) {
            if (card.getCardType() != CardType.LOCOMOTIVE) {
                counts[card.getCardType().ordinal()]++;
            }
        }
        int bestIndex = 0;
        for (int i = 1; i < counts.length; i++) {
            if (counts[i] > counts[bestIndex]) bestIndex = i;
        }
        return CardType.values()[bestIndex];
    }
}
