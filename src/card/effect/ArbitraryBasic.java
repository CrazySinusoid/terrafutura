package card.effect;

import common.Resource;

import java.util.List;

public final class ArbitraryBasic implements Effect {
    private final List<Resource> from;
    private final List<Resource> to;
    private final int pollution;

    public ArbitraryBasic(List<Resource> from, List<Resource> to, int pollution) {
        this.from = from;
        this.to = to;
        this.pollution = pollution;
    }

    @Override
    public boolean check(List<Resource> input, List<Resource> output, int pollution) {
        return input.containsAll(from) && output.size() == to.size() && pollution == this.pollution;
    }

    @Override
    public boolean hasAssistance() {
        return false;
    }

    @Override
    public String state() {
        return "ArbitraryBasic";
    }
}
