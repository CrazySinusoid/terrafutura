package card.effect;

import common.Resource;

import java.util.List;

public final class EffectOr implements Effect {
    private final List<Effect> effects;

    public EffectOr(List<Effect> effects) {
        this.effects = effects;
    }

    @Override
    public boolean check(List<Resource> input, List<Resource> output, int pollution) {
        for (Effect effect : effects) {
            if (effect.check(input, output, pollution)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean hasAssistance() {
        for (Effect effect : effects) {
            if (effect.hasAssistance()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String state() {
        return "EffectOr";
    }
}
