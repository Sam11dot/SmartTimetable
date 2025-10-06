/*package com.AiProject.Timetable.repository;

import com.AiProject.Timetable.entity.LectureRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LectureRequestRepository extends JpaRepository<LectureRequest, Long> {

    // used by service to fetch all lecture requests for a division/year/department
    List<LectureRequest> findByDepartmentIdAndYearIdAndDivisionId(Long departmentId, Long yearId, Long divisionId);

}/* */
/*package com.AiProject.Timetable.repository;

import com.AiProject.Timetable.entity.LectureRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LectureRequestRepository extends JpaRepository<LectureRequest, Long> {

    List<LectureRequest> findByDivisionId(Long divisionId);

    // Optional: filter by department/year/division
    List<LectureRequest> findByDepartmentIdAndYearIdAndDivisionId(Long departmentId, Long yearId, Long divisionId);
}/* */



