package com.amigoscode.springbootlearnersystem.controller;

import com.amigoscode.springbootlearnersystem.entity.Course;
import com.amigoscode.springbootlearnersystem.service.LearnerManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CourseController {
    @Autowired
    private LearnerManagementService learnerManagementService;
    @PostMapping("/courses")
    public Course createCourse(@RequestBody Course course) {
        return learnerManagementService.createCourse(course);
    }
}
