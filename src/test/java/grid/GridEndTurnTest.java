package grid;

import card.Card;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

final class GridEndTurnTest {

    @Test
    void endTurnClearsActivationState() {
        Grid grid = new Grid();
        Card card = new Card(List.of(), 0, null, null);

        GridPosition p = new GridPosition(0, 0);
        grid.putCard(p, card);

        assertTrue(grid.canBeActivated(p));
        grid.setActivated(p);
        assertFalse(grid.canBeActivated(p));

        grid.endTurn();

        assertTrue(grid.canBeActivated(p));
    }
}
