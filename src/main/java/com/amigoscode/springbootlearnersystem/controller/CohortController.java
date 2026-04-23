package com.amigoscode.springbootlearnersystem.controller;

import com.amigoscode.springbootlearnersystem.entity.Cohort;
import com.amigoscode.springbootlearnersystem.entity.Learner;
import com.amigoscode.springbootlearnersystem.service.LearnerManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CohortController {
    @Autowired
    private LearnerManagementService learnerManagementService;

    @PostMapping("/cohorts")
    public Cohort createCohort(@RequestBody Cohort cohort) {
        return learnerManagementService.createCohort(cohort);
    }

    @PostMapping("/assignLearner")
    public Cohort assignLearnerToCohort(@RequestParam Long learnerId, @RequestParam Long cohortId) {
        return learnerManagementService.assignLearnerToCohort(learnerId, cohortId);
    }

    @PostMapping("/cohorts/{cohortId}/learners")
    public Cohort assignAndCreateLearnersToCohort(@RequestBody List<Learner> Learners, @PathVariable("cohortId") Long cohortId) {
        return learnerManagementService.assignAndCreateLearnersToCohort(Learners, cohortId);

    }
}
