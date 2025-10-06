/*package com.AiProject.Timetable.repository;

import com.AiProject.Timetable.entity.Teacher;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Long> {

  

  }*/
  package com.AiProject.Timetable.repository;

import com.AiProject.Timetable.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Long> {

    // Fetch teachers by Subject ID (many-to-many relationship)
    List<Teacher> findBySubjects_Id(Long subjectId);
}

