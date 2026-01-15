package command;

import card.RewardTarget;
import common.Resource;

import java.util.ArrayList;
import java.util.List;

public final class SelectReward {

    private Integer player;
    private RewardTarget target;
    private final List<Resource> selection = new ArrayList<>();

    public void setReward(int player, RewardTarget target, Resource[] reward) {
        this.player = player;
        this.target = target;
        selection.clear();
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
        if (!target.canPutResources(List.of(resource))) {
            return false;
        }
        target.putResources(List.of(resource));
        selection.remove(resource);
        return true;
    }

    public String state() {
        return "SelectReward";
    }
}
