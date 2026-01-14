package command;

import common.Points;
import common.Resource;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class ScoringMethod {
    private final List<Resource> resources;
    private final Points pointsPerCombination;
    private Optional<Points> calculatedTotal = Optional.empty();

    public ScoringMethod(List<Resource> resources, Points pointsPerCombination) {
        this.resources = resources;
        this.pointsPerCombination = pointsPerCombination;
    }

    public void selectThisMethodAndCalculate() {
        if (calculatedTotal.isPresent()) {
            return;
        }

        Map<Resource, Integer> counts = new HashMap<>();
        for (Resource r : resources) {
            counts.put(r, counts.getOrDefault(r, 0) + 1);
        }

        int min = Integer.MAX_VALUE;
        for (int v : counts.values()) {
            if (v < min) {
                min = v;
            }
        }

        if (min == Integer.MAX_VALUE) {
            min = 0;
        }

        calculatedTotal = Optional.of(new Points(min * pointsPerCombination.value));
    }

    public String state() {
        return "ScoringMethod";
    }
}
