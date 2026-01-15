package card;

import common.Resource;
import card.effect.Effect;

import java.util.ArrayList;
import java.util.List;

public final class Card implements RewardTarget {

    private final List<Resource> resources;
    private final int pollutionSpaces;
    private final Effect upperEffect;
    private final Effect lowerEffect;

    public Card(List<Resource> resources, int pollutionSpaces, Effect upperEffect, Effect lowerEffect) {
        this.resources = new ArrayList<>(resources);
        this.pollutionSpaces = pollutionSpaces;
        this.upperEffect = upperEffect;
        this.lowerEffect = lowerEffect;
    }

    public boolean canPutResources(List<Resource> res) {
        List<Resource> copy = new ArrayList<>(resources);
        for (Resource r : res) {
            if (!copy.remove(r)) {
                return false;
            }
        }
        return true;
    }

    public void putResources(List<Resource> res) {
        for (Resource r : res) {
            resources.remove(r);
        }
    }

    public boolean canGetResources(List<Resource> res) {
        return resources.size() + res.size() <= pollutionSpaces + resources.size();
    }

    public void getResources(List<Resource> res) {
        resources.addAll(res);
    }

    public boolean check(List<Resource> input, List<Resource> output, int pollution) {
        if (upperEffect == null) {
            return false;
        }
        if (!canPutResources(input)) {
            return false;
        }
        if (!canGetResources(output)) {
            return false;
        }
        if (pollution > pollutionSpaces) {
            return false;
        }
        return upperEffect.check(input, output, pollution);
    }

    public boolean checkLower(List<Resource> input, List<Resource> output, int pollution) {
        if (lowerEffect == null) {
            return false;
        }
        if (!canPutResources(input)) {
            return false;
        }
        if (!canGetResources(output)) {
            return false;
        }
        if (pollution > pollutionSpaces) {
            return false;
        }
        return lowerEffect.check(input, output, pollution);
    }

    public boolean hasAssistance() {
        if (upperEffect != null && upperEffect.hasAssistance()) {
            return true;
        }
        if (lowerEffect != null && lowerEffect.hasAssistance()) {
            return true;
        }
        return false;
    }

    public String state() {
        return "Card";
    }
}
