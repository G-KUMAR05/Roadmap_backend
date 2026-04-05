package com.example.demo.controller;

import com.example.demo.model.Roadmap;
import com.example.demo.repository.RoadmapRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/roadmaps")
@CrossOrigin("*")
public class RoadmapController {

    @Autowired
    private RoadmapRepository repo;

    @GetMapping
    public String getData() {
        return repo.findAll().isEmpty() ? "{}" : repo.findAll().get(0).getData();
    }

    @PostMapping
    public void saveData(@RequestBody String data) {
        repo.deleteAll();
        Roadmap r = new Roadmap();
        r.setData(data);
        repo.save(r);
    }
}