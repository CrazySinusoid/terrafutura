package grid;

import card.Card;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public final class Grid {

    private final Map<GridPosition, Card> cards = new HashMap<>();
    private final Map<GridPosition, Integer> pollution = new HashMap<>();
    private final Set<GridPosition> activatedThisTurn = new HashSet<>();
    private List<GridPosition> activationPattern;

    public Optional<Card> getCard(GridPosition position) {
        return Optional.ofNullable(cards.get(position));
    }

    public boolean canPutCard(GridPosition position) {
        if (cards.containsKey(position)) {
            return false;
        }
        return Math.abs(position.x) <= 2 && Math.abs(position.y) <= 2;
    }

    public void putCard(GridPosition position, Card card) {
        cards.put(position, card);
    }

    public boolean canBeActivated(GridPosition position) {
        if (!cards.containsKey(position)) {
            return false;
        }
        if (activatedThisTurn.contains(position)) {
            return false;
        }
        if (activationPattern == null) {
            return true;
        }
        return activationPattern.contains(position);
    }

    public void setActivated(GridPosition position) {
        activatedThisTurn.add(position);
    }

    public void setActivationPattern(List<GridPosition> pattern) {
        activationPattern = pattern;
    }

    public void endTurn() {
        activatedThisTurn.clear();
        activationPattern = null;
    }

    public void addPollution(GridPosition position) {
        pollution.put(position, pollution.getOrDefault(position, 0) + 1);
    }

    public String state() {
        return "Grid";
    }
}
