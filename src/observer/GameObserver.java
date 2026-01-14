package observer;

import java.util.HashMap;
import java.util.Map;

public final class GameObserver {
    private final Map<Integer, TerraFuturaObserverInterface> observers = new HashMap<>();

    public GameObserver(Map<Integer, TerraFuturaObserverInterface> observers) {
        this.observers.putAll(observers);
    }

    public void notifyAll(Map<Integer, String> states) {
        for (Map.Entry<Integer, String> entry : states.entrySet()) {
            TerraFuturaObserverInterface observer = observers.get(entry.getKey());
            if (observer != null) {
                observer.notify(entry.getValue());
            }
        }
    }
}
