package command;

import card.Card;
import grid.Grid;
import grid.GridPosition;
import pile.CardSource;
import pile.Pile;

import java.util.Optional;

public final class MoveCard {

    public boolean moveCard(Pile pile, CardSource source, GridPosition destination, Grid grid) {
        if (!grid.canPutCard(destination)) {
            return false;
        }

        Optional<Card> cardOpt = pile.getCard(source.index);
        if (cardOpt.isEmpty()) {
            return false;
        }

        Card card = pile.takeCard(source.index);
        grid.putCard(destination, card);
        return true;
    }
}
