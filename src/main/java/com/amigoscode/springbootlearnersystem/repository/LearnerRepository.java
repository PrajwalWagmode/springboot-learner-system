package com.amigoscode.springbootlearnersystem.repository;

import com.amigoscode.springbootlearnersystem.entity.Learner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface LearnerRepository extends JpaRepository<Learner,Long> {
    
    //@Query("SELECT l FROM Learner l WHERE LOWER(l.name) = LOWER(:name)")
    Learner findLearnerByName(@Param("name") String name);

    Learner findLearnerByUsername(String username);
}
