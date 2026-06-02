package actions;

import cards.TrainCard;
import map.Route;
import player.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * {@link CardSelectionStrategy} for ferry routes.
 *
 * <p>Claiming rules applied in order:
 * <ol>
 *   <li><b>Locomotive spaces:</b> play exactly {@code locomotiveRequired} Locomotive cards.</li>
 *   <li><b>3-for-1 substitution:</b> if the player is short on Locomotives, any 3 cards
 *       from the remaining hand may substitute for each missing Locomotive.</li>
 *   <li><b>Colour spaces:</b> fill the remaining ({@code distance − locomotiveRequired})
 *       slots with matching colour cards; extra Locomotives serve as wilds.</li>
 * </ol>
 */
public class FerryRouteStrategy implements CardSelectionStrategy {

    /**
     * Selects the cards to spend when claiming a ferry route.
     *
     * @param player the player whose hand is inspected
     * @param route  the ferry route being claimed (must satisfy {@code route.isFerry()})
     * @return the list of cards to discard; sized to exactly cover the route cost
     * @throws Exception if the player cannot afford the ferry under any combination of rules
     */
    @Override
    public List<TrainCard> selectCards(Player player, Route route) throws Exception {
        int locoRequired      = route.getLocomotiveRequired();
        int colourSlotsNeeded = route.getDistance() - locoRequired;

        List<TrainCard> hand     = new ArrayList<>(player.getTrainCards());
        List<TrainCard> selected = new ArrayList<>();

        // Step 1 — use available locomotives up to the required amount
        List<TrainCard> availableLocos = hand.stream()
                .filter(c -> c.getType().isLocomotive())
                .collect(Collectors.toList());
        int locoUsed = Math.min(availableLocos.size(), locoRequired);
        for (int i = 0; i < locoUsed; i++) {
            selected.add(availableLocos.get(i));
            hand.remove(availableLocos.get(i));
        }

        // Step 2 — 3-for-1 substitution for each missing locomotive
        int locoDeficit = locoRequired - locoUsed;
        List<TrainCard> nonLocos = hand.stream()
                .filter(c -> !c.getType().isLocomotive())
                .collect(Collectors.toList());
        if (nonLocos.size() < locoDeficit * 3) {
            throw new Exception(
                    "Not enough cards for this ferry. Requires " + locoRequired +
                    " locomotive(s) — use 3 any-cards per missing locomotive.");
        }
        for (int i = 0; i < locoDeficit * 3; i++) {
            TrainCard sub = nonLocos.get(i);
            selected.add(sub);
            hand.remove(sub);
        }

        // Step 3 — fill colour slots: matching colour first, then extra locomotives as wilds
        String colourName = route.getColour().getName();
        int remaining     = colourSlotsNeeded;

        for (TrainCard card : new ArrayList<>(hand)) {
            if (remaining == 0) break;
            if (!card.getType().isLocomotive() && card.getType().getName().equals(colourName)) {
                selected.add(card);
                hand.remove(card);
                remaining--;
            }
        }
        for (TrainCard card : new ArrayList<>(hand)) {
            if (remaining == 0) break;
            if (card.getType().isLocomotive()) {
                selected.add(card);
                remaining--;
            }
        }

        if (remaining > 0) {
            throw new Exception(
                    "Not enough " + colourName + " cards for the colour spaces on this ferry route.");
        }

        return selected;
    }

}