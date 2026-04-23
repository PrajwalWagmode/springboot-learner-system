package com.amigoscode.springbootlearnersystem.service;

import com.amigoscode.springbootlearnersystem.entity.Cohort;
import com.amigoscode.springbootlearnersystem.entity.Course;
import com.amigoscode.springbootlearnersystem.entity.Learner;
import com.amigoscode.springbootlearnersystem.exception.LearnerNotFoundException;
import com.amigoscode.springbootlearnersystem.repository.CohortRepository;
import com.amigoscode.springbootlearnersystem.repository.CourseRepository;
import com.amigoscode.springbootlearnersystem.repository.LearnerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class LearnerManagementService {

    @Autowired
    private LearnerRepository learnerRepository;
    @Autowired
    private CohortRepository cohortRepository;

    @Autowired
    private CourseRepository courseRepository;

    public Cohort createCohort(Cohort cohort) {
        return cohortRepository.save(cohort);
    }

    public Learner createLearner(Learner learner) {
        return learnerRepository.save(learner);
    }

    public List<Learner> getAllLearners() {
        return learnerRepository.findAll();
    }

    public Learner findLearnerById(Long learnerId) throws LearnerNotFoundException {
        if (learnerRepository.findById(learnerId).isPresent()) {
            return learnerRepository.findById(learnerId).get();
        }
            throw new LearnerNotFoundException("Learner not found, incorrectid provided " + learnerId);
    }

    public Learner findLearnerByName(String learnerName) {
        return learnerRepository.findLearnerByName(learnerName);
    }

    public Cohort assignLearnerToCohort(Long learnerId, Long cohortId) {
        Optional<Learner> learner = learnerRepository.findById(learnerId);
        if (learner.isPresent()) {
            Optional<Cohort> cohort = cohortRepository.findById(cohortId);
            if (cohort.isPresent()) {
                Cohort fetchedCohort= cohort.get();
                fetchedCohort.getLearners().add(learner.get());
                return cohortRepository.save(fetchedCohort);
            }
        }
        return null;
    }


    public Course createCourse(Course course) {
        return courseRepository.save(course);
    }

    public Cohort assignAndCreateLearnersToCohort(List<Learner> learners, Long cohortId) {
        Optional <Cohort> cohortOpt= cohortRepository.findById(cohortId);
        if (cohortOpt.isPresent()) {
            Cohort cohort= cohortOpt.get();
            cohort.getLearners().addAll(learners);
            return cohortRepository.save(cohort);
        }
        return null;
    }
}
