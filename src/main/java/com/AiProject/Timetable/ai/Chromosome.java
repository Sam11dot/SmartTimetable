package com.AiProject.Timetable.ai;

import com.AiProject.Timetable.entity.LectureAssignment;
import java.util.ArrayList;
import java.util.List;

public class Chromosome {

    private List<LectureAssignment> assignments;
    private double fitness;

    // Constructor: initialize with a list of assignments
    public Chromosome(List<LectureAssignment> assignments) {
        // Deep copy to avoid modifying the original list outside
        this.assignments = new ArrayList<>();
        for (LectureAssignment la : assignments) {
            this.assignments.add(copyLectureAssignment(la));
        }
        this.fitness = 0;
    }

    // Getter & setter
    public List<LectureAssignment> getAssignments() {
        return assignments;
    }

    public void setAssignments(List<LectureAssignment> assignments) {
        this.assignments = assignments;
    }

    public double getFitness() {
        return fitness;
    }

    public void setFitness(double fitness) {
        this.fitness = fitness;
    }

    // Deep copy of this Chromosome
    public Chromosome deepCopy() {
        List<LectureAssignment> copiedAssignments = new ArrayList<>();
        for (LectureAssignment la : assignments) {
            copiedAssignments.add(copyLectureAssignment(la));
        }
        Chromosome copy = new Chromosome(copiedAssignments);
        copy.setFitness(this.fitness);
        return copy;
    }

    // Utility: shallow copy of a LectureAssignment
    private LectureAssignment copyLectureAssignment(LectureAssignment src) {
        LectureAssignment copy = new LectureAssignment();
        copy.setId(src.getId());
        copy.setTeacher(src.getTeacher());
        copy.setSubject(src.getSubject());
        copy.setBatch(src.getBatch());
        copy.setDivision(src.getDivision());
        copy.setDepartment(src.getDepartment());
        copy.setYear(src.getYear());
        copy.setType(src.getType());
        copy.setDayIndex(src.getDayIndex());
        copy.setSlotIndex(src.getSlotIndex());
        copy.setDuration(src.getDuration());
        copy.setAssignedClassroomId(src.getAssignedClassroomId());
        return copy;
    }
}
