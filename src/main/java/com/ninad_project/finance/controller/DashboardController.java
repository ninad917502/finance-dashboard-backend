package com.ninad_project.finance.controller;

import com.ninad_project.finance.service.DashboardService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final DashboardService service;

    public DashboardController(DashboardService service) {
        this.service = service;
    }

    @GetMapping("/summary")
    public Map<String, Double> summary() {
        return service.summary();
    }

    @GetMapping("/category")
    public Map<String, Double> category() {
        return service.categoryWise();
    }
}
