package com.amigoscode.springbootlearnersystem.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Cohort {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long cohortId;

    private String cohortName;
    @ManyToMany(cascade = {jakarta.persistence.CascadeType.ALL} )
//    @JoinTable(
//        name = "cohort_learner",
//        joinColumns = @JoinColumn(name = "cohort_id"),
//        inverseJoinColumns = @JoinColumn(name = "learner_id")
//    )
//    @JsonIgnore
    private List<Learner> learners;
    @ManyToOne
    private Course course;

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public Cohort(Long cohortId, String cohortName, List<Learner> learners) {
        this.cohortId = cohortId;
        this.cohortName = cohortName;
        this.learners = learners;
    }

    public Cohort() {

    }

    public Long getCohortId() {
        return cohortId;
    }

    public void setCohortId(Long cohortId) {
        this.cohortId = cohortId;
    }

    public String getCohortName() {
        return cohortName;
    }

    public void setCohortName(String cohortName) {
        this.cohortName = cohortName;
    }

    public List<Learner> getLearners() {
        return learners;
    }

    public void setLearners(List<Learner> learners) {
        this.learners = learners;
    }

//    @Id
//    @GeneratedValue(strategy = GenerationType.AUTO)
//    private Long cohortId;
//
//    private String cohortName;
//
//    public Cohort() {}
//
//    public Long getCohortId() {
//        return cohortId;
//    }
//
//    public void setCohortId(Long cohortId) {
//        this.cohortId = cohortId;
//    }
//
//    public String getCohortName() {
//        return cohortName;
//    }
//
//    public void setCohortName(String cohortName) {
//        this.cohortName = cohortName;
//    }
}
