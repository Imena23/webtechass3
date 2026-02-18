package com.example.webtechass2.repository.student;

import com.example.webtechass2.model.student.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByMajorIgnoreCase(String major);

    List<Student> findByGpaGreaterThanEqual(Double gpa);
}
