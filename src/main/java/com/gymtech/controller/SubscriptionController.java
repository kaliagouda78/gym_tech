package com.gymtech.controller;

import com.gymtech.entity.Subscription;
import com.gymtech.entity.GymPlan;
import com.gymtech.entity.Member; // Import Member
import com.gymtech.exception.ResourceNotFoundException; // <--- Import your new Exception
import com.gymtech.repository.SubscriptionRepository;
import com.gymtech.repository.GymPlanRepository;
import com.gymtech.repository.MemberRepository; // Import Member Repo
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/subscriptions")
public class SubscriptionController {

    @Autowired
    private SubscriptionRepository subscriptionRepository;

    @Autowired
    private GymPlanRepository planRepository;
    
    @Autowired
    private MemberRepository memberRepository; // Add this to check member existence too

    @PostMapping
    public Subscription createSubscription(@RequestBody Subscription sub) {
        
        // 1. Check if the Member exists
        Member member = memberRepository.findById(sub.getMember().getId())
            .orElseThrow(() -> new ResourceNotFoundException("Member not found with id: " + sub.getMember().getId()));

        // 2. Check if the Plan exists
        GymPlan plan = planRepository.findById(sub.getPlan().getId())
            .orElseThrow(() -> new ResourceNotFoundException("Gym Plan not found with id: " + sub.getPlan().getId()));
        
        // 3. Set the details
        sub.setMember(member);
        sub.setPlan(plan);
        sub.setStartDate(LocalDate.now());
        sub.setEndDate(LocalDate.now().plusMonths(plan.getDurationInMonths()));
        sub.setStatus("ACTIVE");
        
        return subscriptionRepository.save(sub);
    }

    @GetMapping
    public List<Subscription> getAllSubscriptions() {
        return subscriptionRepository.findAll();
    }
}