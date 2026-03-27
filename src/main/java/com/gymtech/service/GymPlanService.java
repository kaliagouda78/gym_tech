package com.gymtech.service;

import com.gymtech.entity.GymPlan;
import java.util.List;

public interface GymPlanService {
    GymPlan createPlan(GymPlan plan);
    List<GymPlan> getAllPlans();
    GymPlan getPlanById(Long id);
}