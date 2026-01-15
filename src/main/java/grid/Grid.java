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
    private GridPosition lastPlaced;

    public Optional<Card> getCard(GridPosition position) {
        return Optional.ofNullable(cards.get(position));
    }

    public boolean canPutCard(GridPosition position) {
        if (cards.containsKey(position)) {
            return false;
        }

        if (cards.isEmpty()) {
            return true;
        }

        int minX = position.x;
        int maxX = position.x;
        int minY = position.y;
        int maxY = position.y;

        for (GridPosition p : cards.keySet()) {
            minX = Math.min(minX, p.x);
            maxX = Math.max(maxX, p.x);
            minY = Math.min(minY, p.y);
            maxY = Math.max(maxY, p.y);
        }

        return (maxX - minX <= 2) && (maxY - minY <= 2);
    }

    public void putCard(GridPosition position, Card card) {
        cards.put(position, card);
        lastPlaced = position;
    }

    public boolean canBeActivated(GridPosition position) {
        if (!cards.containsKey(position)) {
            return false;
        }
        if (activatedThisTurn.contains(position)) {
            return false;
        }

        if (activationPattern != null) {
            return activationPattern.contains(position);
        }

        if (lastPlaced == null) {
            return true;
        }

        return position.x == lastPlaced.x || position.y == lastPlaced.y;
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
        lastPlaced = null;
    }

    public void addPollution(GridPosition position) {
        pollution.put(position, pollution.getOrDefault(position, 0) + 1);
    }

    public String state() {
        return "Grid";
    }
}
