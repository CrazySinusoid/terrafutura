package command;

import card.Card;
import common.Resource;
import grid.Grid;
import grid.GridPosition;

import java.util.List;

public final class ProcessActionAssistance {

    public boolean activateCard(
            Card card,
            Grid grid,
            int assistingPlayer,
            Card assistingCard,
            List<Resource> inputs,
            List<Resource> outputs,
            List<GridPosition> pollution
    ) {
        if (card == null) {
            return false;
        }
        if (assistingCard == null) {
            return false;
        }
        if (!card.hasAssistance()) {
            return false;
        }

        return true;
    }
}
