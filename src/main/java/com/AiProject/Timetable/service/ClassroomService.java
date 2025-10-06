package com.AiProject.Timetable.service;

import com.AiProject.Timetable.entity.Classroom;
import com.AiProject.Timetable.repository.ClassroomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClassroomService {

    @Autowired
    private ClassroomRepository classroomRepo;

    public List<Classroom> getAllClassrooms() {
        return classroomRepo.findAll();
    }

    public Classroom getClassroomById(Long id) {
        return classroomRepo.findById(id).orElse(null);
    }

    public Classroom saveClassroom(Classroom classroom) {
        return classroomRepo.save(classroom);
    }

    public void deleteClassroom(Long id) {
        classroomRepo.deleteById(id);
    }
}
