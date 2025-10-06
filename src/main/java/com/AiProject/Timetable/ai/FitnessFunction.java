package com.AiProject.Timetable.ai;

import com.AiProject.Timetable.entity.LectureAssignment;
import java.util.*;

public class FitnessFunction {

    final int daysPerWeek;
    final int slotsPerDay;
    final int lunchSlotIndex;

    // Penalty constants
    private final double TEACHER_CLASH_PENALTY = 50.0;
    private final double CLASSROOM_CLASH_PENALTY = 40.0;
    private final double UNASSIGNED_PENALTY = 200.0;
    private final double LUNCH_PENALTY = 500.0;

    // NEW penalties
    private final double LAB_SPLIT_PENALTY = 300.0;
    private final double MULTIPLE_LABS_PENALTY = 400.0;
    private final double TUT_SPLIT_PENALTY = 250.0;
    private final double LEC_DURING_LAB_TUT_PENALTY = 200.0;

    public FitnessFunction(int daysPerWeek, int slotsPerDay, int lunchSlotIndex) {
        this.daysPerWeek = daysPerWeek;
        this.slotsPerDay = slotsPerDay;
        this.lunchSlotIndex = lunchSlotIndex;
    }

    public double calculateFitness(Chromosome chromosome) {
        double score = 2000.0; // start with base score

        List<LectureAssignment> list = chromosome.getAssignments();

        // Trackers
        Map<String, Integer> teacherSlotCount = new HashMap<>();
        Map<String, Integer> classroomSlotCount = new HashMap<>();
        Map<Long, Integer> batchLabCount = new HashMap<>();

        for (LectureAssignment la : list) {
            if (la.getDayIndex() == null || la.getSlotIndex() == null || la.getDayIndex() < 0 || la.getSlotIndex() < 0) {
                score -= UNASSIGNED_PENALTY;
                continue;
            }

            // Teacher clash
            Long tid = la.getTeacher() != null ? la.getTeacher().getId() : -1L;
            String tKey = tid + "-" + la.getDayIndex() + "-" + la.getSlotIndex();
            teacherSlotCount.put(tKey, teacherSlotCount.getOrDefault(tKey, 0) + 1);

            // Classroom clash
            Long roomId = la.getAssignedClassroomId() != null ? la.getAssignedClassroomId() : -1L;
            String rKey = roomId + "-" + la.getDayIndex() + "-" + la.getSlotIndex();
            classroomSlotCount.put(rKey, classroomSlotCount.getOrDefault(rKey, 0) + 1);

            // No lecture in lunch
            if (la.getSlotIndex() == lunchSlotIndex) {
                score -= LUNCH_PENALTY;
            }

            // === LAB constraints ===
            if ("LAB".equalsIgnoreCase(la.getType())) {
                Long batchId = la.getBatch() != null ? la.getBatch().getId() : null;
                if (batchId != null) {
                    batchLabCount.put(batchId, batchLabCount.getOrDefault(batchId, 0) + 1);
                }

                // LAB must be 2 consecutive slots
                if (la.getDuration() < 2) {
                    score -= LAB_SPLIT_PENALTY;
                }

                // LAB cannot overlap lunch
                if (la.getSlotIndex() == lunchSlotIndex - 1 || la.getSlotIndex() == lunchSlotIndex) {
                    score -= LAB_SPLIT_PENALTY;
                }
            }

            // === TUT constraints ===
            if ("TUT".equalsIgnoreCase(la.getType())) {
                // Must come in pairs → handled by checking same day, consecutive slots
                boolean hasPair = list.stream().anyMatch(other ->
                        other != la &&
                                "TUT".equalsIgnoreCase(other.getType()) &&
                                Objects.equals(other.getBatch(), la.getBatch()) &&
                                Objects.equals(other.getDayIndex(), la.getDayIndex()) &&
                                Math.abs(other.getSlotIndex() - la.getSlotIndex()) == 1
                );
                if (!hasPair) {
                    score -= TUT_SPLIT_PENALTY;
                }

                // Cannot overlap lunch
                if (la.getSlotIndex() == lunchSlotIndex - 1 || la.getSlotIndex() == lunchSlotIndex) {
                    score -= TUT_SPLIT_PENALTY;
                }
            }
        }

        // Penalize teacher & classroom clashes
        for (int count : teacherSlotCount.values()) {
            if (count > 1) score -= (count - 1) * TEACHER_CLASH_PENALTY;
        }
        for (int count : classroomSlotCount.values()) {
            if (count > 1) score -= (count - 1) * CLASSROOM_CLASH_PENALTY;
        }

        // Penalize >1 LAB per batch per week
        for (int count : batchLabCount.values()) {
            if (count > 1) score -= (count - 1) * MULTIPLE_LABS_PENALTY;
        }

        // Penalize LEC during LAB/TUT block
        for (LectureAssignment la : list) {
            if ("LEC".equalsIgnoreCase(la.getType())) {
                boolean clashesWithBlock = list.stream().anyMatch(other ->
                        !"LEC".equalsIgnoreCase(other.getType()) &&
                                Objects.equals(other.getDayIndex(), la.getDayIndex()) &&
                                Objects.equals(other.getSlotIndex(), la.getSlotIndex())
                );
                if (clashesWithBlock) {
                    score -= LEC_DURING_LAB_TUT_PENALTY;
                }
            }
        }

        double finalScore = Math.max(score, 0);
        chromosome.setFitness(finalScore);
        return finalScore;
    }
}
