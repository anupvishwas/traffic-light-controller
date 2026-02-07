package com.traffic.service;

import org.springframework.stereotype.Service;

import com.traffic.domain.*;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;

@Service
public class TrafficLightService {

    private final IntersectionState state = new IntersectionState();
    private final List<String> history = new CopyOnWriteArrayList<>();
    private final ReentrantLock lock = new ReentrantLock();

    public IntersectionState getCurrentState() {
        return state;
    }

    public List<String> getHistory() {
        return history;
    }

    public void changeSequence(Set<Direction> greenDirections) {
        lock.lock();
        try {
            if (state.isPaused()) {
                throw new IllegalStateException("Traffic light system is paused");
            }

            state.getLights().values()
                    .forEach(light -> light.setColor(LightColor.RED));

            for (Direction direction : greenDirections) {
                state.getLights().get(direction).setColor(LightColor.GREEN);
            }

            ConflictValidator.validateNoConflict(state.getLights());
            history.add("Changed green directions: " + greenDirections);

        } finally {
            lock.unlock();
        }
    }

    public void pause() {
        state.pause();
        history.add("System paused");
    }

    public void resume() {
        state.resume();
        history.add("System resumed");
    }
}
