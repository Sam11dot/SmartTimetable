/*package com.AiProject.Timetable.repository;

import com.AiProject.Timetable.entity.GeneratedTimetable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GeneratedTimetableRepository extends JpaRepository<GeneratedTimetable, Long> {
}/*
 * 
 */
package com.AiProject.Timetable.repository;

import com.AiProject.Timetable.entity.GeneratedTimetable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GeneratedTimetableRepository extends JpaRepository<GeneratedTimetable, Long> {

    // Fetch the most recently generated timetable for a given division
    Optional<GeneratedTimetable> findTopByDivisionIdOrderByGenerationDateDesc(Long divisionId);

    GeneratedTimetable findFirstByDivisionIdOrderByGenerationDateDesc(Long divisionId);
}
