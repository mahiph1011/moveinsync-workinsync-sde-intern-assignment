package com.moveinsync.assignment.service;

import com.moveinsync.assignment.entity.Route;
import com.moveinsync.assignment.repository.RouteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RouteService {
    private final RouteRepository repo;

    public RouteService(RouteRepository repo) { this.repo = repo; }

    public Route create(Route r) { return repo.save(r); }
    public List<Route> all() { return repo.findAll(); }
}
