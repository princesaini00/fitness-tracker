package com.project.fitness.Controller;

import com.project.fitness.Service.RecommendationService;
import com.project.fitness.dto.ActivityResponse;
import com.project.fitness.dto.RecommendationRequest;
import com.project.fitness.entity.Activity;
import com.project.fitness.entity.Recommendation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recommendation")
@RequiredArgsConstructor
public class RecommendationController {

    private final RecommendationService recommendationService;

    @PostMapping("/generate")
    public ResponseEntity<Recommendation> generateRecommendation(@RequestBody RecommendationRequest request) {
        Recommendation recommendation = recommendationService.generateRecommendation(request);
        return ResponseEntity.ok(recommendation);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Recommendation>> getUserRecommendation(@PathVariable String userId) {
        List<Recommendation> recommendationList = recommendationService.getRecommendationByUserId(userId);
        return ResponseEntity.ok(recommendationList);
    }

    @GetMapping("/activity/{activityId}")
    public ResponseEntity<List<Recommendation>> getActivityRecommendation(@PathVariable String activityId) {
        List<Recommendation> recommendationList = recommendationService.getRecommendationByActivityId(activityId);
        return ResponseEntity.ok(recommendationList);
    }
}
