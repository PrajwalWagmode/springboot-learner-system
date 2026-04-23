package com.amigoscode.springbootlearnersystem.repository;

import com.amigoscode.springbootlearnersystem.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

}
