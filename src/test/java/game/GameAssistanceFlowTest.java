package game;

import api.TerraFuturaInterface;
import card.Card;
import common.Resource;
import grid.Grid;
import grid.GridPosition;
import observer.GameObserver;
import observer.TerraFuturaObserverInterface;
import org.junit.jupiter.api.Test;
import pile.CardSource;
import pile.Deck;
import pile.Pile;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

final class GameAssistanceFlowTest {

    @Test
    void assistanceLeadsToSelectReward() {
        Card main = new Card(List.of(), 0, null, null);
        Card helper = new Card(List.of(), 0, null, null);

        Pile pile = new Pile(List.of(main, helper), List.of());

        class FakeObserver implements TerraFuturaObserverInterface {
            String last;
            @Override public void notify(String s) { last = s; }
        }
        FakeObserver obs = new FakeObserver();

        TerraFuturaInterface game = new Game(
                new int[]{1},
                new Grid(),
                Map.of(Deck.I, pile),
                new GameObserver(Map.of(1, obs))
        );

        game.takeCard(1, new CardSource(Deck.I, 1), new GridPosition(0, 0));
        game.takeCard(1, new CardSource(Deck.I, 2), new GridPosition(1, 0));

        assertTrue(game.activateCard(
                1,
                new GridPosition(0, 0),
                List.of(),
                List.of(),
                List.of(),
                1,
                new GridPosition(1, 0)
        ));

        assertEquals("SelectReward", obs.last);
    }
}
