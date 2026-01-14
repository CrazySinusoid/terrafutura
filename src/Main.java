import game.Game;
import grid.Grid;
import observer.GameObserver;
import observer.TerraFuturaObserverInterface;
import pile.Deck;
import pile.Pile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class Main {
    public static Game createGame(
            int[] players,
            Map<Deck, Pile> piles,
            Map<Integer, TerraFuturaObserverInterface> observers
    ) {
        Grid grid = new Grid();
        GameObserver gameObserver = new GameObserver(observers);
        return new Game(players, grid, piles, gameObserver);
    }
}
