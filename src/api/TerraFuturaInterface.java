package api;

import java.util.List;

import common.Resource;
import grid.GridPosition;
import pile.CardSource;
import pile.Deck;

public interface TerraFuturaInterface {
    boolean takeCard(int playerId, CardSource source, GridPosition destination);
    boolean discardLastCardFromDeck(int playerId, Deck deck);
    boolean activateCard(
            int playerId,
            GridPosition cardPosition,
            List<Resource> inputs,
            List<Resource> outputs,
            List<GridPosition> pollution,
            Integer otherPlayerId,
            GridPosition otherCard
    );
    boolean selectReward(int playerId, Resource resource);
    boolean selectActivationPattern(int playerId, int cardId);
    boolean selectScoring(int playerId, int cardId);
    boolean turnFinished(int playerId);
}
