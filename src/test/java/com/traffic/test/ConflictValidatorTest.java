package com.traffic.test;

import org.junit.jupiter.api.Test;

import com.traffic.domain.ConflictValidator;
import com.traffic.domain.Direction;
import com.traffic.domain.LightColor;
import com.traffic.domain.TrafficLight;

import java.util.EnumMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ConflictValidatorTest {

    @Test
    void shouldAllowSingleGreenDirection() {
        Map<Direction, TrafficLight> lights = new EnumMap<>(Direction.class);
        lights.put(Direction.NORTH, new TrafficLight(Direction.NORTH, LightColor.GREEN));
        lights.put(Direction.SOUTH, new TrafficLight(Direction.SOUTH, LightColor.RED));

        assertDoesNotThrow(() ->
                ConflictValidator.validateNoConflict(lights)
        );
    }

    @Test
    void shouldThrowExceptionWhenNorthAndSouthAreGreen() {
        Map<Direction, TrafficLight> lights = new EnumMap<>(Direction.class);
        lights.put(Direction.NORTH, new TrafficLight(Direction.NORTH, LightColor.GREEN));
        lights.put(Direction.SOUTH, new TrafficLight(Direction.SOUTH, LightColor.GREEN));

        assertThrows(IllegalStateException.class, () ->
                ConflictValidator.validateNoConflict(lights)
        );
    }

    @Test
    void shouldThrowExceptionWhenEastAndWestAreGreen() {
        Map<Direction, TrafficLight> lights = new EnumMap<>(Direction.class);
        lights.put(Direction.EAST, new TrafficLight(Direction.EAST, LightColor.GREEN));
        lights.put(Direction.WEST, new TrafficLight(Direction.WEST, LightColor.GREEN));

        assertThrows(IllegalStateException.class, () ->
                ConflictValidator.validateNoConflict(lights)
        );
    }
}
