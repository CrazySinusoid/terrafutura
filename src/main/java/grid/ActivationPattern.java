package grid;

import java.util.List;

public final class ActivationPattern {
    private final List<GridPosition> pattern;
    private boolean selected;

    public ActivationPattern(List<GridPosition> pattern) {
        this.pattern = pattern;
        this.selected = false;
    }

    public void select() {
        selected = true;
    }

    boolean isSelected() {
        return selected;
    }

    public List<GridPosition> positions() {
        return pattern;
    }


    public String state() {
        return "ActivationPattern";
    }
}
