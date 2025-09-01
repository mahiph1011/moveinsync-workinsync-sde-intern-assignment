package com.moveinsync.assignment.controller;

import com.moveinsync.assignment.dto.RouteRequest;
import com.moveinsync.assignment.entity.Route;
import com.moveinsync.assignment.service.RouteService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/routes")
public class RouteController {
    private final RouteService routeService;
    public RouteController(RouteService routeService) { this.routeService = routeService; }

    @PostMapping
    public ResponseEntity<Route> create(@Valid @RequestBody RouteRequest req) {
        Route r = new Route(req.name(), req.startPoint(), req.endPoint());
        return ResponseEntity.ok(routeService.create(r));
    }

    @GetMapping
    public List<Route> all() {
        return routeService.all();
    }
}
