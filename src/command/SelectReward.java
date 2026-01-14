package command;

import card.Card;
import common.Resource;

import java.util.ArrayList;
import java.util.List;

public final class SelectReward {
    private Integer player;
    private final List<Resource> selection = new ArrayList<>();

    public void setReward(int player, Card card, Resource[] reward) {
        this.player = player;
        for (Resource r : reward) {
            selection.add(r);
        }
    }

    public boolean canSelectReward(Resource resource) {
        return selection.contains(resource);
    }

    public boolean selectReward(Resource resource) {
        if (!canSelectReward(resource)) {
            return false;
        }
        selection.remove(resource);
        return true;
    }

    public String state() {
        return "SelectReward";
    }
}
