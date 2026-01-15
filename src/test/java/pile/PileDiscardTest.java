package pile;

import card.Card;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

final class PileDiscardTest {

    @Test
    void discardRefillsFromHiddenUsingStrategy() {
        Card v1 = new Card(List.of(), 0, null, null);
        Card v2 = new Card(List.of(), 0, null, null);
        Card h1 = new Card(List.of(), 0, null, null);

        CardDrawStrategy strategy = size -> 0;

        Pile pile = new Pile(
                List.of(v1, v2),
                List.of(h1),
                strategy
        );

        pile.removeLastCard();

        assertTrue(pile.getCard(2).isPresent());
        assertSame(h1, pile.getCard(2).get());
    }
}
