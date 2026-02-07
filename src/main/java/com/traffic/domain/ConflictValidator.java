package com.traffic.domain;

import java.util.Map;
import java.util.Set;

public class ConflictValidator {

    private static final Set<Set<Direction>> CONFLICT_GROUPS = Set.of(
            Set.of(Direction.NORTH, Direction.SOUTH),
            Set.of(Direction.EAST, Direction.WEST)
    );

    public static void validateNoConflict(Map<Direction, TrafficLight> lights) {
        for (Set<Direction> group : CONFLICT_GROUPS) {
            long greenCount = group.stream()
                    .filter(d -> lights.get(d).getColor() == LightColor.GREEN)
                    .count();

            if (greenCount > 1) {
                throw new IllegalStateException("Conflicting directions cannot be GREEN at the same time");
            }
        }
    }
}
