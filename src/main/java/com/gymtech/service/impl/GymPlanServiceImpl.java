package com.gymtech.service.impl;

import com.gymtech.entity.GymPlan;
import com.gymtech.repository.GymPlanRepository;
import com.gymtech.service.GymPlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GymPlanServiceImpl implements GymPlanService {

    @Autowired
    private GymPlanRepository gymPlanRepository;

    @Override
    public GymPlan createPlan(GymPlan plan) {
        return gymPlanRepository.save(plan);
    }

    @Override
    public List<GymPlan> getAllPlans() {
        return gymPlanRepository.findAll();
    }
    
    @Override
    public GymPlan getPlanById(Long id) {
        return gymPlanRepository.findById(id).orElse(null);
    }
}