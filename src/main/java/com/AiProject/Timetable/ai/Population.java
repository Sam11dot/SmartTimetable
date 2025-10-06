package com.AiProject.Timetable.ai;

import com.AiProject.Timetable.entity.LectureAssignment;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Population {

    private List<Chromosome> chromosomes = new ArrayList<>();
    private final Random rand = new Random();

    public Population() {
        // Empty constructor: population will be initialized manually
    }

    public Population(int size) {
        this.chromosomes = new ArrayList<>(size);
    }

    public void initialize(List<LectureAssignment> seed, int daysPerWeek, int slotsPerDay, int lunchSlotIndex, List<Long> classroomIds) {
        int populationSize = Math.max(20, seed.size() * 2);

        for (int i = 0; i < populationSize; i++) {
            List<LectureAssignment> assignmentsCopy = new ArrayList<>();
            for (LectureAssignment la : seed) {
                LectureAssignment copy = shallowCopy(la);

                int day = rand.nextInt(daysPerWeek);
                int slot;

                switch (la.getType() != null ? la.getType().toUpperCase() : "LEC") {
                    case "LAB":
                        // LAB gets 2 consecutive slots, avoid lunch
                        do {
                            slot = rand.nextInt(slotsPerDay - 1);
                        } while (slot == lunchSlotIndex - 1 || slot == lunchSlotIndex);
                        copy.setDuration(2);
                        break;
                    case "TUT":
                        // TUT: 1-hour, avoid lunch
                        do {
                            slot = rand.nextInt(slotsPerDay);
                        } while (slot == lunchSlotIndex);
                        copy.setDuration(1);
                        break;
                    default:
                        // LEC: single slot, avoid lunch
                        do {
                            slot = rand.nextInt(slotsPerDay);
                        } while (slot == lunchSlotIndex);
                        copy.setDuration(1);
                        break;
                }

                copy.setDayIndex(day);
                copy.setSlotIndex(slot);

                // assign random classroom
                if (!classroomIds.isEmpty()) {
                    copy.setAssignedClassroomId(classroomIds.get(rand.nextInt(classroomIds.size())));
                }

                assignmentsCopy.add(copy);
            }

            chromosomes.add(new Chromosome(assignmentsCopy));
        }
    }

    public List<Chromosome> getChromosomes() {
        return chromosomes;
    }

    public void setChromosomes(List<Chromosome> list) {
        this.chromosomes = list;
    }

    public void addChromosome(Chromosome chromosome) {
        if (chromosome != null) {
            chromosomes.add(chromosome);
        }
    }

    public int size() {
        return chromosomes.size();
    }

    private LectureAssignment shallowCopy(LectureAssignment src) {
        LectureAssignment copy = new LectureAssignment();
        copy.setId(src.getId());
        copy.setTeacher(src.getTeacher());
        copy.setSubject(src.getSubject());
        copy.setBatch(src.getBatch());
        copy.setDivision(src.getDivision());
        copy.setType(src.getType());
        copy.setDayIndex(src.getDayIndex());
        copy.setSlotIndex(src.getSlotIndex());
        copy.setDuration(src.getDuration());
        copy.setAssignedClassroomId(src.getAssignedClassroomId());
        return copy;
    }
}
