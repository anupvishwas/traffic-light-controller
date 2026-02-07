package com.traffic.domain;

import java.util.EnumMap;
import java.util.Map;

public class IntersectionState {

    private final Map<Direction, TrafficLight> lights;
    private boolean paused;

    public IntersectionState() {
        this.lights = new EnumMap<>(Direction.class);
        for (Direction direction : Direction.values()) {
            lights.put(direction, new TrafficLight(direction, LightColor.RED));
        }
        this.paused = false;
    }

    public Map<Direction, TrafficLight> getLights() {
        return lights;
    }

    public boolean isPaused() {
        return paused;
    }

    public void pause() {
        this.paused = true;
    }

    public void resume() {
        this.paused = false;
    }
}
