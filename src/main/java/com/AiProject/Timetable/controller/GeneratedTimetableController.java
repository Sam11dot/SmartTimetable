package com.AiProject.Timetable.controller;

import com.AiProject.Timetable.dto.LectureAssignmentDTO;
import com.AiProject.Timetable.service.GeneratedTimetableService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/timetable")
public class GeneratedTimetableController {

    @Autowired
    private GeneratedTimetableService timetableService;

    @GetMapping("/generate/{divisionId}")
    public List<LectureAssignmentDTO> generateTimetable(@PathVariable Long divisionId){
        return timetableService.generateTimetable(divisionId);
    }
}
