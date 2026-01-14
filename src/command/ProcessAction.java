package command;

import card.Card;
import common.Resource;
import grid.Grid;
import grid.GridPosition;

import java.util.List;

public final class ProcessAction {

    public boolean activateCard(
            Card card,
            Grid grid,
            List<Resource> inputs,
            List<Resource> outputs,
            List<GridPosition> pollution
    ) {
        if (!card.check(inputs, outputs, pollution.size())) {
            return false;
        }

        if (!card.canPutResources(inputs)) {
            return false;
        }

        if (!card.canGetResources(outputs)) {
            return false;
        }

        card.putResources(inputs);
        card.getResources(outputs);

        for (GridPosition p : pollution) {
            grid.addPollution(p);
        }

        return true;
    }
}
