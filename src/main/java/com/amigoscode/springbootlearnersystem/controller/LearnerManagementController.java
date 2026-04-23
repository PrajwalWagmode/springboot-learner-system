package com.amigoscode.springbootlearnersystem.controller;

import com.amigoscode.springbootlearnersystem.entity.Learner;
import com.amigoscode.springbootlearnersystem.exception.LearnerNotFoundException;
import com.amigoscode.springbootlearnersystem.service.LearnerManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
public class LearnerManagementController {

    @Autowired
    private LearnerManagementService learnerManagementService;

    @PostMapping("/learners")
    public Learner createLearner(@RequestBody Learner learner) {
        return learnerManagementService.createLearner(learner);
    }
    @GetMapping("/learners")
    public List<Learner> fetchLearnerByName(@RequestParam(value = "learnerName", required = false) String learnerName,
                                       @RequestParam(value = "learnerId", required = false) Long learnerId) throws LearnerNotFoundException {
        if (learnerName == null && learnerId == null) {
            return learnerManagementService.getAllLearners();
        }
        if (learnerId == null) {
            Learner learner = learnerManagementService.findLearnerByName(learnerName);
            return List.of(learner);
        }
        Learner learner = learnerManagementService.findLearnerById(learnerId);
        return List.of(learner);
    }
    

    @ExceptionHandler(LearnerNotFoundException.class)
    public ResponseEntity<String> handleLearnerNotFoundException(LearnerNotFoundException e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
    }



}
