package grid;

import card.Card;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

final class GridTest {

    @Test
    void dynamic3x3BoundsAreEnforced() {
        Grid grid = new Grid();
        Card card = new Card(List.of(), 0, null, null);

        GridPosition p0 = new GridPosition(5, 5);
        assertTrue(grid.canPutCard(p0));
        grid.putCard(p0, card);

        GridPosition p1 = new GridPosition(7, 7);
        assertTrue(grid.canPutCard(p1));
        grid.putCard(p1, card);

        assertFalse(grid.canPutCard(new GridPosition(8, 5)));
        assertFalse(grid.canPutCard(new GridPosition(5, 8)));
    }

    @Test
    void activationOnlyInSameRowOrColumnAsLastPlaced() {
        Grid grid = new Grid();
        Card card = new Card(List.of(), 0, null, null);

        GridPosition center = new GridPosition(0, 0);
        grid.putCard(center, card);

        GridPosition sameRow = new GridPosition(2, 0);
        GridPosition sameCol = new GridPosition(0, -2);
        GridPosition diagonal = new GridPosition(1, 1);

        grid.putCard(sameRow, card);
        grid.putCard(sameCol, card);
        grid.putCard(diagonal, card);

        assertFalse(grid.canBeActivated(center));
        assertFalse(grid.canBeActivated(sameRow));
        assertFalse(grid.canBeActivated(sameCol));
        assertTrue(grid.canBeActivated(diagonal));
    }
}
