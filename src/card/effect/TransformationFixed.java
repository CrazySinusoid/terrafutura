package card.effect;

import common.Resource;

import java.util.List;

public final class TransformationFixed implements Effect {
    private final List<Resource> from;
    private final List<Resource> to;
    private final int pollution;

    public TransformationFixed(List<Resource> from, List<Resource> to, int pollution) {
        this.from = from;
        this.to = to;
        this.pollution = pollution;
    }

    @Override
    public boolean check(List<Resource> input, List<Resource> output, int pollution) {
        return input.containsAll(from) && output.containsAll(to) && pollution == this.pollution;
    }

    @Override
    public boolean hasAssistance() {
        return false;
    }

    @Override
    public String state() {
        return "TransformationFixed";
    }
}
