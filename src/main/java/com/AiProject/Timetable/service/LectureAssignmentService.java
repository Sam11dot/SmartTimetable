package com.AiProject.Timetable.service;

import com.AiProject.Timetable.dto.LectureAssignmentDTO;
import com.AiProject.Timetable.entity.*;
import com.AiProject.Timetable.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LectureAssignmentService {

    @Autowired
    private LectureAssignmentRepository lectureAssignmentRepo;
    @Autowired
    private TeacherRepository teacherRepo;
    @Autowired
    private SubjectRepository subjectRepo;
    @Autowired
    private DivisionRepository divisionRepo;
    @Autowired
    private BatchRepository batchRepo;
    @Autowired
    private DepartmentRepository departmentRepo;
    @Autowired
    private YearRepository yearRepo;
    @Autowired
    private ClassroomRepository classroomRepo;

    // Convert Entity → DTO
    private LectureAssignmentDTO toDTO(LectureAssignment la) {
        String classroomName = la.getAssignedClassroomId() != null
                ? classroomRepo.findById(la.getAssignedClassroomId())
                    .map(Classroom::getRoomNumber)
                    .orElse("TBD")
                : "TBD";

        return new LectureAssignmentDTO(la, classroomName);
    }

    // Convert DTO → Entity
    private LectureAssignment toEntity(LectureAssignmentDTO dto) {
        LectureAssignment la = new LectureAssignment();

        if (dto.getTeacherId() != null)
            teacherRepo.findById(dto.getTeacherId()).ifPresent(la::setTeacher);
        if (dto.getSubjectId() != null)
            subjectRepo.findById(dto.getSubjectId()).ifPresent(la::setSubject);
        if (dto.getDivisionId() != null)
            divisionRepo.findById(dto.getDivisionId()).ifPresent(la::setDivision);
        if (dto.getBatchId() != null)
            batchRepo.findById(dto.getBatchId()).ifPresent(la::setBatch);
        if (dto.getYearId() != null) {
            yearRepo.findById(dto.getYearId()).ifPresent(y -> {
                la.setYear(y);
                la.setDepartment(y.getDepartment());
            });
        }

        la.setType(dto.getType());
        la.setDuration(dto.getDuration());
        la.setDayIndex(dto.getDayIndex());
        la.setSlotIndex(dto.getSlotIndex());
        la.setAssignedClassroomId(dto.getAssignedClassroomId());

        return la;
    }

    // --- CRUD Methods ---
    public LectureAssignmentDTO saveAssignmentDTO(LectureAssignmentDTO dto) {
        return toDTO(lectureAssignmentRepo.save(toEntity(dto)));
    }

    public LectureAssignmentDTO updateAssignmentDTO(Long id, LectureAssignmentDTO dto) {
        return lectureAssignmentRepo.findById(id).map(existing -> {
            if (dto.getTeacherId() != null)
                teacherRepo.findById(dto.getTeacherId()).ifPresent(existing::setTeacher);
            if (dto.getSubjectId() != null)
                subjectRepo.findById(dto.getSubjectId()).ifPresent(existing::setSubject);
            if (dto.getDivisionId() != null)
                divisionRepo.findById(dto.getDivisionId()).ifPresent(existing::setDivision);
            if (dto.getBatchId() != null)
                batchRepo.findById(dto.getBatchId()).ifPresent(existing::setBatch);
            if (dto.getYearId() != null) {
                yearRepo.findById(dto.getYearId()).ifPresent(y -> {
                    existing.setYear(y);
                    existing.setDepartment(y.getDepartment());
                });
            }
            existing.setType(dto.getType());
            existing.setDuration(dto.getDuration());
            existing.setDayIndex(dto.getDayIndex());
            existing.setSlotIndex(dto.getSlotIndex());
            existing.setAssignedClassroomId(dto.getAssignedClassroomId());

            return toDTO(lectureAssignmentRepo.save(existing));
        }).orElse(null);
    }

    public void deleteAssignment(Long id) {
        lectureAssignmentRepo.deleteById(id);
    }

    public List<LectureAssignmentDTO> getAllAssignmentsDTO() {
        return lectureAssignmentRepo.findAll().stream()
                .map(this::toDTO).collect(Collectors.toList());
    }

    public LectureAssignmentDTO getAssignmentByIdDTO(Long id) {
        return lectureAssignmentRepo.findById(id).map(this::toDTO).orElse(null);
    }

    // --- FETCH BY DIVISION ---
    public List<LectureAssignmentDTO> getAssignmentsByDivisionDTO(Long divisionId) {
        return lectureAssignmentRepo.findAssignmentsByDivisionId(divisionId)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<LectureAssignmentDTO> getAssignmentsByDivisionAndBatchDTO(Long divisionId, Long batchId) {
        return lectureAssignmentRepo.findAssignmentsByDivisionAndBatchId(divisionId, batchId)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }
}
