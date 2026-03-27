package com.gymtech.controller;

import com.gymtech.entity.GymPlan;
import com.gymtech.service.GymPlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/plans")
public class GymPlanController {

    @Autowired
    private GymPlanService gymPlanService;

    // POST: Create a new Plan (Only Admin should do this really, but we test now)
    // URL: http://localhost:9090/api/plans
    @PostMapping
    public GymPlan addPlan(@RequestBody GymPlan plan) {
        return gymPlanService.createPlan(plan);
    }

    // GET: See all Plans
    // URL: http://localhost:9090/api/plans
    @GetMapping
    public List<GymPlan> getAllPlans() {
        return gymPlanService.getAllPlans();
    }
}