package com.traffic.controller;

import com.traffic.domain.Direction;
import com.traffic.domain.IntersectionState;
import com.traffic.service.TrafficLightService;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/traffic")
public class TrafficLightController {

    private final TrafficLightService service;

    public TrafficLightController(TrafficLightService service) {
        this.service = service;
    }

    @GetMapping("/state")
    public IntersectionState getState() {
        return service.getCurrentState();
    }

    @GetMapping("/history")
    public List<String> history() {
        return service.getHistory();
    }

    @PostMapping("/sequence")
    public void changeSequence(@RequestBody Set<Direction> directions) {
        service.changeSequence(directions);
    }

    @PostMapping("/pause")
    public void pause() {
        service.pause();
    }

    @PostMapping("/resume")
    public void resume() {
        service.resume();
    }
}
