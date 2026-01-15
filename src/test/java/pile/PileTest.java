package pile;

import card.Card;
import pile.CardDrawStrategy;
import pile.Pile;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

final class PileTest {

    @Test
    void deterministicDrawFromHiddenCards() {
        Card c1 = new Card(List.of(), 0, null, null);
        Card c2 = new Card(List.of(), 0, null, null);
        Card hidden = new Card(List.of(), 0, null, null);

        CardDrawStrategy strategy = size -> 0;

        Pile pile = new Pile(
                List.of(c1, c2),
                List.of(hidden),
                strategy
        );

        Card taken = pile.takeCard(1);

        assertSame(c1, taken);
        assertTrue(pile.getCard(2).isPresent());
    }
}
