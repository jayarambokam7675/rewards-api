package com.rewards.rewards_api.controller;

import com.rewards.rewards_api.dto.RewardResponse;
import com.rewards.rewards_api.service.RewardService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class RewardController {

    private final RewardService rewardService;

    public RewardController(RewardService rewardService) {
        this.rewardService = rewardService;
    }

    @GetMapping("/rewards")
    public List<RewardResponse> getRewards() {
        return rewardService.calculateRewards();
    }
}