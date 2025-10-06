/*package com.AiProject.Timetable.repository;

import com.AiProject.Timetable.entity.LectureAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LectureAssignmentRepository extends JpaRepository<LectureAssignment, Long> {

    // Fetch all lecture assignments by division
    List<LectureAssignment> findByDivisionId(Long divisionId);

}
*/
/*package com.AiProject.Timetable.repository;

import com.AiProject.Timetable.entity.LectureAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LectureAssignmentRepository extends JpaRepository<LectureAssignment, Long> {

    // Use nested properties for queries (teacher, subject, division, batch)
    List<LectureAssignment> findByDivisionIdAndBatchId(Long divisionId, Long batchId);
    
    // Or fetch all assignments of a particular division
    List<LectureAssignment> findByDivisionId(Long divisionId);
}

/* */
package com.AiProject.Timetable.repository;

import com.AiProject.Timetable.entity.LectureAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LectureAssignmentRepository extends JpaRepository<LectureAssignment, Long> {

    // Fetch all assignments by division, including related entities
    @Query("SELECT la FROM LectureAssignment la " +
           "LEFT JOIN FETCH la.teacher t " +
           "LEFT JOIN FETCH la.subject s " +
           "LEFT JOIN FETCH la.division d " +
           "LEFT JOIN FETCH la.batch b " +
           "WHERE d.id = :divisionId")
    List<LectureAssignment> findAssignmentsByDivisionId(@Param("divisionId") Long divisionId);

    // Fetch all assignments by division + batch
    @Query("SELECT la FROM LectureAssignment la " +
           "LEFT JOIN FETCH la.teacher t " +
           "LEFT JOIN FETCH la.subject s " +
           "LEFT JOIN FETCH la.division d " +
           "LEFT JOIN FETCH la.batch b " +
           "WHERE d.id = :divisionId AND b.id = :batchId")
    List<LectureAssignment> findAssignmentsByDivisionAndBatchId(
            @Param("divisionId") Long divisionId,
            @Param("batchId") Long batchId
    );

    List<LectureAssignment> findAssignmentsByBatchId(Long batchId);
}

