package com.gymtech.repository;

import com.gymtech.entity.GymPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GymPlanRepository extends JpaRepository<GymPlan, Long> {
    // We can add custom queries later if needed
}