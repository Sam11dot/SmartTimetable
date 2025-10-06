package com.AiProject.Timetable.repository;

import com.AiProject.Timetable.entity.Classroom;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClassroomRepository extends JpaRepository<Classroom, Long> {

    List<Classroom> findByType(String string);}
