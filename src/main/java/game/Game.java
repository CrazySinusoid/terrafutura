package game;

import api.TerraFuturaInterface;
import command.*;
import common.Resource;
import grid.ActivationPattern;
import grid.Grid;
import grid.GridPosition;
import observer.GameObserver;
import pile.CardSource;
import pile.Deck;
import pile.Pile;
import card.Card;

import java.util.List;
import java.util.Map;

public final class Game implements TerraFuturaInterface {

    private GameState state;

    private final int[] players;
    private int onTurn;
    private int turnNumber;

    private final Grid grid;
    private final Map<Deck, Pile> piles;
    private final GameObserver observer;

    private final MoveCard moveCard;
    private final ProcessAction processAction;
    private final ProcessActionAssistance processActionAssistance;

    private SelectReward currentReward;
    private ActivationPattern currentActivationPattern;
    private ScoringMethod currentScoring;

    public Game(int[] players, Grid grid, Map<Deck, Pile> piles, GameObserver observer) {
        this.players = players;
        this.grid = grid;
        this.piles = piles;
        this.observer = observer;

        this.onTurn = players[0];
        this.turnNumber = 1;
        this.state = GameState.TakeCardNoCardDiscarded;

        this.moveCard = new MoveCard();
        this.processAction = new ProcessAction();
        this.processActionAssistance = new ProcessActionAssistance();
    }

    private boolean isOnTurn(int playerId) {
        return playerId == onTurn;
    }

    private void nextPlayer() {
        int idx = 0;
        for (int i = 0; i < players.length; i++) {
            if (players[i] == onTurn) {
                idx = i;
                break;
            }
        }
        onTurn = players[(idx + 1) % players.length];
        turnNumber++;
    }

    private void notifyState() {
        observer.notifyAll(
                Map.ofEntries(
                        java.util.Arrays.stream(players)
                                .mapToObj(p -> Map.entry(p, state.name()))
                                .toArray(Map.Entry[]::new)
                )
        );
    }

    @Override
    public boolean discardLastCardFromDeck(int playerId, Deck deck) {
        if (!isOnTurn(playerId)) {
            return false;
        }
        if (state != GameState.TakeCardNoCardDiscarded) {
            return false;
        }
        Pile pile = piles.get(deck);
        if (pile == null) {
            return false;
        }
        pile.removeLastCard();
        state = GameState.TakeCardCardDiscarded;
        notifyState();
        return true;
    }

    @Override
    public boolean takeCard(int playerId, CardSource source, GridPosition destination) {
        if (!isOnTurn(playerId)) {
            return false;
        }
        if (state != GameState.TakeCardNoCardDiscarded &&
                state != GameState.TakeCardCardDiscarded) {
            return false;
        }
        Pile pile = piles.get(source.deck);
        if (pile == null) {
            return false;
        }
        if (!moveCard.moveCard(pile, source, destination, grid)) {
            return false;
        }

        state = GameState.ActivateCard;
        notifyState();
        return true;
    }

    @Override
    public boolean activateCard(
            int playerId,
            GridPosition cardPosition,
            List<Resource> inputs,
            List<Resource> outputs,
            List<GridPosition> pollution,
            Integer otherPlayerId,
            GridPosition otherCard
    ) {
        if (!isOnTurn(playerId)) {
            return false;
        }
        if (state != GameState.ActivateCard) {
            return false;
        }
        if (!grid.canBeActivated(cardPosition)) {
            return false;
        }

        Card card = grid.getCard(cardPosition).orElse(null);
        if (card == null) {
            return false;
        }

        if (otherPlayerId == null && otherCard == null) {
            if (!processAction.activateCard(card, grid, inputs, outputs, pollution)) {
                return false;
            }
            grid.setActivated(cardPosition);

            if (turnNumber >= 1 && turnNumber <= 9) {
                state = GameState.ActivateCard;
            } else {
                state = GameState.TakeCardNoCardDiscarded;
                grid.endTurn();
                nextPlayer();
            }

            notifyState();
            return true;
        }

        if (otherPlayerId == null || otherCard == null) {
            return false;
        }

        Card assisting = grid.getCard(otherCard).orElse(null);
        if (assisting == null) {
            return false;
        }

        if (!processActionAssistance.activateCard(
                card,
                grid,
                otherPlayerId,
                assisting,
                inputs,
                outputs,
                pollution
        )) {
            return false;
        }

        currentReward = new SelectReward();
        state = GameState.SelectReward;
        notifyState();
        return true;
    }

    @Override
    public boolean selectReward(int playerId, Resource resource) {
        if (state != GameState.SelectReward) {
            return false;
        }
        if (currentReward == null) {
            return false;
        }
        if (!currentReward.selectReward(resource)) {
            return false;
        }
        currentReward = null;
        state = GameState.ActivateCard;
        notifyState();
        return true;
    }

    @Override
    public boolean selectActivationPattern(int playerId, int cardId) {
        if (!isOnTurn(playerId)) {
            return false;
        }
        if (state != GameState.SelectActivationPattern) {
            return false;
        }
        if (currentActivationPattern == null) {
            return false;
        }
        currentActivationPattern.select();
        grid.setActivationPattern(currentActivationPattern.positions());
        state = GameState.ActivateCard;
        notifyState();
        return true;
    }

    @Override
    public boolean selectScoring(int playerId, int cardId) {
        if (!isOnTurn(playerId)) {
            return false;
        }
        if (state != GameState.SelectScoringMethod) {
            return false;
        }
        if (currentScoring == null) {
            return false;
        }

        currentScoring.selectThisMethodAndCalculate();

        observer.notifyAll(
                Map.of(playerId, "SCORING_DONE")
        );

        currentScoring = null;
        state = GameState.Finish;
        notifyState();
        return true;
    }

    @Override
    public boolean turnFinished(int playerId) {
        if (!isOnTurn(playerId)) {
            return false;
        }
        if (state != GameState.ActivateCard) {
            return false;
        }
        state = GameState.TakeCardNoCardDiscarded;
        grid.endTurn();
        nextPlayer();
        notifyState();
        return true;
    }
}
