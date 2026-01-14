package pile;

import java.util.Random;

public final class DefaultCardDrawStrategy implements CardDrawStrategy {

    private final Random random = new Random();

    @Override
    public int chooseIndex(int visibleSize) {
        return random.nextInt(visibleSize);
    }
}
