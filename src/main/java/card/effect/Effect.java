package card.effect;

import common.Resource;

import java.util.List;

public interface Effect {
    boolean check(List<Resource> input, List<Resource> output, int pollution);
    boolean hasAssistance();
    String state();
}
