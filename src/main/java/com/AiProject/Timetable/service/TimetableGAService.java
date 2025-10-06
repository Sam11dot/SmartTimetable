package com.AiProject.Timetable.service;

import com.AiProject.Timetable.dto.LectureAssignmentDTO;
import com.AiProject.Timetable.entity.*;
import com.AiProject.Timetable.repository.*;
import com.AiProject.Timetable.ai.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class TimetableGAService {

    @Autowired private LectureAssignmentRepository lectureAssignmentRepo;
    @Autowired private GeneratedTimetableRepository generatedTimetableRepo;
    @Autowired private ClassroomRepository classroomRepo;
    @Autowired private DivisionRepository divisionRepo;

    private static final int DAYS_PER_WEEK = 6;
    private static final int SLOTS_PER_DAY = 8;
    private static final int LUNCH_SLOT_INDEX = 4;

    private final ObjectMapper mapper = new ObjectMapper();

    /**
     * Generate timetable and return DTOs directly
     */
    public List<LectureAssignmentDTO> generateAndGetTimetable(
            Long departmentId, Long yearId, Long divisionId) {

        List<LectureAssignment> assignments = lectureAssignmentRepo.findAssignmentsByDivisionId(divisionId);
        if (assignments == null || assignments.isEmpty()) return new ArrayList<>();

        // Shallow copy assignments to work with GA
        List<LectureAssignment> seed = assignments.stream()
                .map(this::shallowCopyLecture)
                .collect(Collectors.toList());

        List<Long> classroomIds = classroomRepo.findAll().stream()
                .map(Classroom::getId)
                .collect(Collectors.toList());

        Random rand = new Random();
        int populationSize = Math.max(20, seed.size() * 2);
        Population population = new Population(populationSize);

        // Initialize GA population
        for (int p = 0; p < populationSize; p++) {
            List<LectureAssignment> chromList = new ArrayList<>();
            for (LectureAssignment base : seed) {
                LectureAssignment copy = shallowCopyLecture(base);
                int day = rand.nextInt(DAYS_PER_WEEK);
                int slot;
                do { slot = rand.nextInt(SLOTS_PER_DAY); } while (slot == LUNCH_SLOT_INDEX);

                copy.setDayIndex(day);
                copy.setSlotIndex(slot);
                if (!classroomIds.isEmpty()) {
                    copy.setAssignedClassroomId(classroomIds.get(rand.nextInt(classroomIds.size())));
                }
                chromList.add(copy);
            }
            Chromosome ch = new Chromosome(chromList);
            population.addChromosome(ch);
        }

        FitnessFunction fitness = new FitnessFunction(DAYS_PER_WEEK, SLOTS_PER_DAY, LUNCH_SLOT_INDEX);
        GeneticAlgorithm ga = new GeneticAlgorithm(fitness);

        // Evaluate fitness
        for (Chromosome c : population.getChromosomes()) fitness.calculateFitness(c);

        // Run GA
        Chromosome best = ga.run(population, 200);

        // Save timetable to DB as JSON
        try {
            List<Map<String, Object>> outList = new ArrayList<>();
            for (LectureAssignment la : best.getAssignments()) {
                Map<String, Object> m = new HashMap<>();
                m.put("assignmentId", la.getId());
                m.put("subject", la.getSubject() != null ? la.getSubject().getName() : "-");
                m.put("teacherId", la.getTeacher() != null ? la.getTeacher().getId() : null);
                m.put("teacherName", la.getTeacher() != null ? la.getTeacher().getName() : "-");
                m.put("dayIndex", la.getDayIndex());
                m.put("slotIndex", la.getSlotIndex());
                m.put("roomId", la.getAssignedClassroomId());
                m.put("type", la.getType());
                outList.add(m);
            }
            String json = mapper.writeValueAsString(outList);

            GeneratedTimetable gt = new GeneratedTimetable();
            gt.setDepartmentId(departmentId);
            gt.setYearId(yearId);
            gt.setDivisionId(divisionId);
            gt.setJsonData(json);
            generatedTimetableRepo.save(gt);

        } catch (Exception e) {
            throw new RuntimeException("Failed to save timetable", e);
        }

        // Convert best GA assignments to DTOs for frontend
        return best.getAssignments().stream().map(this::toDTO).collect(Collectors.toList());
    }

    private LectureAssignmentDTO toDTO(LectureAssignment la) {
        LectureAssignmentDTO dto = new LectureAssignmentDTO();
        dto.setId(la.getId());
        dto.setSubjectName(la.getSubject() != null ? la.getSubject().getName() : "-");
        dto.setTeacherName(la.getTeacher() != null ? la.getTeacher().getName() : "-");
        dto.setType(la.getType());
        dto.setBatchName(la.getBatch() != null ? la.getBatch().getBatchName() : "-");
        dto.setClassroomName(la.getAssignedClassroomId() != null
                ? classroomRepo.findById(la.getAssignedClassroomId()).map(Classroom::getRoomNumber).orElse("TBD")
                : "TBD");
        dto.setDayIndex(la.getDayIndex());
        dto.setSlotIndex(la.getSlotIndex());
        return dto;
    }

    private LectureAssignment shallowCopyLecture(LectureAssignment src) {
        LectureAssignment c = new LectureAssignment();
        c.setId(src.getId());
        c.setTeacher(src.getTeacher());
        c.setSubject(src.getSubject());
        c.setDepartment(src.getDepartment());
        c.setYear(src.getYear());
        c.setDivision(src.getDivision());
        c.setBatch(src.getBatch());
        c.setType(src.getType());
        c.setDayIndex(src.getDayIndex());
        c.setSlotIndex(src.getSlotIndex());
        c.setAssignedClassroomId(src.getAssignedClassroomId());
        return c;
    }
}
