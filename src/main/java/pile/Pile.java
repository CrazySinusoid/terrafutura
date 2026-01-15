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
    private final CardDrawStrategy drawStrategy;

    public Pile(
            List<Card> visibleCards,
            List<Card> hiddenCards,
            CardDrawStrategy drawStrategy
    ) {
        this.visibleCards = new ArrayList<>(visibleCards);
        this.hiddenCards = new ArrayDeque<>(hiddenCards);
        this.drawStrategy = drawStrategy;
    }

    public Pile(List<Card> visibleCards, List<Card> hiddenCards) {
        this(visibleCards, hiddenCards, new DefaultCardDrawStrategy());
    }

    public Optional<Card> getCard(int index) {
        if (index < 1 || index > visibleCards.size()) {
            return Optional.empty();
        }
        return Optional.ofNullable(visibleCards.get(index - 1));
    }

    public Card takeCard(int index) {
        Card taken = visibleCards.remove(index - 1);
        refillVisible();
        return taken;
    }

    public void removeLastCard() {
        if (!visibleCards.isEmpty()) {
            visibleCards.remove(visibleCards.size() - 1);
            refillVisible();
        }
    }

    private void refillVisible() {
        if (hiddenCards.isEmpty()) {
            return;
        }
        int index = drawStrategy.chooseIndex(hiddenCards.size());
        Card chosen = hiddenCards.stream().skip(index).findFirst().orElse(null);
        if (chosen != null) {
            hiddenCards.remove(chosen);
            visibleCards.add(chosen);
        }
    }

    public String state() {
        return "Pile";
    }
}
