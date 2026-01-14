package pile;

import card.Card;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Optional;

public final class Pile {
    private final List<Card> visibleCards;
    private final Deque<Card> hiddenCards;

    public Pile(List<Card> visibleCards, List<Card> hiddenCards) {
        this.visibleCards = new ArrayList<>(visibleCards);
        this.hiddenCards = new ArrayDeque<>(hiddenCards);
    }

    public Optional<Card> getCard(int index) {
        if (index < 1 || index > visibleCards.size()) {
            return Optional.empty();
        }
        return Optional.ofNullable(visibleCards.get(index - 1));
    }

    public Card takeCard(int index) {
        Card taken = visibleCards.remove(index - 1);
        if (!hiddenCards.isEmpty()) {
            visibleCards.add(hiddenCards.removeFirst());
        }
        return taken;
    }

    public void removeLastCard() {
        if (!visibleCards.isEmpty()) {
            visibleCards.remove(visibleCards.size() - 1);
            if (!hiddenCards.isEmpty()) {
                visibleCards.add(hiddenCards.removeFirst());
            }
        }
    }

    public String state() {
        return "Pile";
    }
}
