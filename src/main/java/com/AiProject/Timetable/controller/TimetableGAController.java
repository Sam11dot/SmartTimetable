package com.AiProject.Timetable.controller;

import com.AiProject.Timetable.dto.LectureAssignmentDTO;
import com.AiProject.Timetable.service.TimetableGAService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/timetable")
public class TimetableGAController {

    @Autowired
    private TimetableGAService timetableService;

    // Fetch all lecture assignments for a division (optionally filtered by batch)
    @GetMapping("/fetch-assignments")
    public List<LectureAssignmentDTO> fetchAssignments(
            @RequestParam Long divisionId,
            @RequestParam(required = false) Long batchId
    ) {
        if (batchId != null) {
            return timetableService.generateAndGetTimetable(null, null, divisionId).stream()
                    .filter(dto -> dto.getBatchName() != null && dto.getBatchName().equals("Batch " + batchId))
                    .toList();
        }
        return timetableService.generateAndGetTimetable(null, null, divisionId);
    }

    // Generate timetable manually using GA and return DTOs
    @PostMapping("/generate")
    public List<LectureAssignmentDTO> generateTimetable(
            @RequestParam Long departmentId,
            @RequestParam Long yearId,
            @RequestParam Long divisionId
    ) {
        return timetableService.generateAndGetTimetable(departmentId, yearId, divisionId);
    }
}
