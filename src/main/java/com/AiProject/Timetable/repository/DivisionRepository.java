/*package com.AiProject.Timetable.repository;

import com.AiProject.Timetable.entity.Division;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DivisionRepository extends JpaRepository<Division, Long> {
    List<Division> findByYearId(Long yearId);
}*/
package com.AiProject.Timetable.repository;

import com.AiProject.Timetable.entity.Division;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DivisionRepository extends JpaRepository<Division, Long> { }
