package com.AiProject.Timetable.repository;

import com.AiProject.Timetable.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Long> {

    // Derived query method to fetch subjects by department
    List<Subject> findByDepartmentId(Long departmentId);
}
