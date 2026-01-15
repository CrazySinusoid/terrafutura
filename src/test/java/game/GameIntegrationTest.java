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

final class GameIntegrationTest {

    @Test
    void basicTurnFlowWorks() {
        Card card = new Card(List.of(), 0, null, null);

        Pile pile = new Pile(
                List.of(card),
                List.of()
        );

        class FakeObserver implements TerraFuturaObserverInterface {
            String lastState;

            @Override
            public void notify(String gameState) {
                lastState = gameState;
            }
        }

        FakeObserver observer = new FakeObserver();

        TerraFuturaInterface game = new Game(
                new int[]{1},
                new Grid(),
                Map.of(Deck.I, pile),
                new GameObserver(Map.of(1, observer))
        );

        assertTrue(
                game.takeCard(
                        1,
                        new CardSource(Deck.I, 1),
                        new GridPosition(0, 0)
                )
        );

        assertEquals("ActivateCard", observer.lastState);

        assertTrue(game.turnFinished(1));
        assertEquals("TakeCardNoCardDiscarded", observer.lastState);
    }
}
