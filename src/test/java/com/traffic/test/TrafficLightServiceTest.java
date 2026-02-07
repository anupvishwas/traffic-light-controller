package com.traffic.test;

import org.junit.jupiter.api.Test;

import com.traffic.domain.Direction;
import com.traffic.domain.LightColor;
import com.traffic.service.TrafficLightService;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class TrafficLightServiceTest {

    @Test
    void shouldChangeGreenDirectionSuccessfully() {
        TrafficLightService service = new TrafficLightService();

        service.changeSequence(Set.of(Direction.NORTH));

        assertEquals(
                LightColor.GREEN,
                service.getCurrentState()
                       .getLights()
                       .get(Direction.NORTH)
                       .getColor()
        );
    }

    @Test
    void shouldNotAllowConflictingGreenDirections() {
        TrafficLightService service = new TrafficLightService();

        assertThrows(IllegalStateException.class, () ->
                service.changeSequence(Set.of(Direction.NORTH, Direction.SOUTH))
        );
    }

    @Test
    void shouldPauseSystemAndRejectStateChanges() {
        TrafficLightService service = new TrafficLightService();

        service.pause();

        assertThrows(IllegalStateException.class, () ->
                service.changeSequence(Set.of(Direction.EAST))
        );
    }

    @Test
    void shouldResumeSystemAndAllowStateChanges() {
        TrafficLightService service = new TrafficLightService();

        service.pause();
        service.resume();

        assertDoesNotThrow(() ->
                service.changeSequence(Set.of(Direction.WEST))
        );
    }

    @Test
    void shouldRecordHistoryForStateChanges() {
        TrafficLightService service = new TrafficLightService();

        service.changeSequence(Set.of(Direction.NORTH));
        service.pause();
        service.resume();

        assertEquals(3, service.getHistory().size());
    }
}
