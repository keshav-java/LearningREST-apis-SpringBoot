package com.keshavgoswami.LearningRestAPIs.repository;

import com.keshavgoswami.LearningRestAPIs.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long>{


}
