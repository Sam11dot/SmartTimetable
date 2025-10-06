package com.AiProject.Timetable.controller;

import com.AiProject.Timetable.entity.Subject;
import com.AiProject.Timetable.service.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/subjects")

public class SubjectController {

    @Autowired
    private SubjectService subjectService;

    @GetMapping
    public List<Subject> getAllSubjects() {
        return subjectService.getAllSubjects();
    }

    @GetMapping("/{id}")
    public Subject getSubjectById(@PathVariable Long id) {
        return subjectService.getSubjectById(id);
    }

    @PostMapping
    public Subject createSubject(@RequestBody Subject subject) {
        return subjectService.saveSubject(subject);
    }

    @PutMapping("/{id}")
    public Subject updateSubject(@PathVariable Long id, @RequestBody Subject subject) {
        Subject existing = subjectService.getSubjectById(id);
        if(existing != null){
            existing.setName(subject.getName());
            existing.setCode(subject.getCode());
            existing.setCredits(subject.getCredits());
            existing.setType(subject.getType());
            return subjectService.saveSubject(existing);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteSubject(@PathVariable Long id) {
        subjectService.deleteSubject(id);
        return "Subject deleted successfully";
    }
}
