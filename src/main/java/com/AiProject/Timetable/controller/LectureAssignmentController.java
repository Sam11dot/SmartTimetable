/*package com.AiProject.Timetable.controller;

import com.AiProject.Timetable.entity.LectureAssignment;
import com.AiProject.Timetable.service.LectureAssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/lecture-assignments")

public class LectureAssignmentController {

    @Autowired
    private LectureAssignmentService assignmentService;

    @GetMapping
    public List<LectureAssignment> getAllAssignments() {
        return assignmentService.getAllAssignments();
    }

    @GetMapping("/{id}")
    public LectureAssignment getAssignmentById(@PathVariable Long id) {
        return assignmentService.getAssignmentById(id);
    }

    @PostMapping
    public LectureAssignment createAssignment(@RequestBody LectureAssignment assignment) {
        return assignmentService.saveAssignment(assignment);
    }

    @PutMapping("/{id}")
    public LectureAssignment updateAssignment(@PathVariable Long id, @RequestBody LectureAssignment assignment) {
        LectureAssignment existing = assignmentService.getAssignmentById(id);
        if(existing != null){
            existing.setTeacher(assignment.getTeacher());
            existing.setSubject(assignment.getSubject());
            existing.setBatch(assignment.getBatch());
          //  existing.setHoursPerWeek(assignment.getHoursPerWeek());
            return assignmentService.saveAssignment(existing);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteAssignment(@PathVariable Long id) {
        assignmentService.deleteAssignment(id);
        return "Lecture Assignment deleted successfully";
    }
}
/* */
package com.AiProject.Timetable.controller;

import com.AiProject.Timetable.dto.LectureAssignmentDTO;
import com.AiProject.Timetable.service.LectureAssignmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lecture-assignments")
public class LectureAssignmentController {

    @Autowired
    private LectureAssignmentService assignmentService;

    @GetMapping
    public List<LectureAssignmentDTO> getAllAssignments() {
        return assignmentService.getAllAssignmentsDTO();
    }

    @GetMapping("/{id}")
    public LectureAssignmentDTO getAssignmentById(@PathVariable Long id) {
        return assignmentService.getAssignmentByIdDTO(id);
    }

    @GetMapping("/division/{divisionId}")
    public List<LectureAssignmentDTO> getAssignmentsByDivision(@PathVariable Long divisionId) {
        return assignmentService.getAssignmentsByDivisionDTO(divisionId);
    }

    @GetMapping("/division/{divisionId}/batch/{batchId}")
    public List<LectureAssignmentDTO> getAssignmentsByDivisionAndBatch(
            @PathVariable Long divisionId,
            @PathVariable Long batchId) {
        return assignmentService.getAssignmentsByDivisionAndBatchDTO(divisionId, batchId);
    }

    @PostMapping
    public LectureAssignmentDTO createAssignment(@RequestBody LectureAssignmentDTO dto) {
        return assignmentService.saveAssignmentDTO(dto);
    }

    @PutMapping("/{id}")
    public LectureAssignmentDTO updateAssignment(@PathVariable Long id, @RequestBody LectureAssignmentDTO dto) {
        return assignmentService.updateAssignmentDTO(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deleteAssignment(@PathVariable Long id) {
        assignmentService.deleteAssignment(id);
        return "Lecture Assignment deleted successfully";
    }
}
