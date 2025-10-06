package com.AiProject.Timetable.ai;

import com.AiProject.Timetable.entity.LectureAssignment;
import java.util.*;

public class GeneticAlgorithm {

    private final FitnessFunction fitnessFunction;
    private final Random rand = new Random();

    private final double MUTATION_RATE = 0.1;
    private final double CROSSOVER_RATE = 0.7;

    public GeneticAlgorithm(FitnessFunction fitnessFunction) {
        this.fitnessFunction = fitnessFunction;
    }

    // Run GA for N generations
    public Chromosome run(Population population, int generations) {

        Chromosome best = null;

        for (int gen = 0; gen < generations; gen++) {

            // Evaluate fitness
            for (Chromosome c : population.getChromosomes()) {
                fitnessFunction.calculateFitness(c);
            }

            // Sort by fitness descending
            population.getChromosomes().sort(Comparator.comparingDouble(Chromosome::getFitness).reversed());

            if (best == null || population.getChromosomes().get(0).getFitness() > best.getFitness()) {
                best = population.getChromosomes().get(0).deepCopy();
            }

            // Selection & reproduction
            Population nextGen = new Population(population.size());

            while (nextGen.getChromosomes().size() < population.size()) {

                Chromosome parent1 = tournamentSelection(population);
                Chromosome parent2 = tournamentSelection(population);

                // Crossover
                Chromosome child1 = parent1.deepCopy();
                Chromosome child2 = parent2.deepCopy();

                if (rand.nextDouble() < CROSSOVER_RATE) {
                    crossover(child1, child2);
                }

                // Mutation
                mutate(child1);
                mutate(child2);

                nextGen.addChromosome(child1);
                nextGen.addChromosome(child2);
            }

            population.setChromosomes(nextGen.getChromosomes());
        }

        return best;
    }

    // Tournament selection
    private Chromosome tournamentSelection(Population population) {
        int tournamentSize = Math.min(5, population.getChromosomes().size());
        Chromosome best = null;
        for (int i = 0; i < tournamentSize; i++) {
            Chromosome c = population.getChromosomes().get(rand.nextInt(population.getChromosomes().size()));
            if (best == null || c.getFitness() > best.getFitness()) best = c;
        }
        return best;
    }

    // Single-point crossover
    private void crossover(Chromosome c1, Chromosome c2) {
        int point = rand.nextInt(c1.getAssignments().size());
        for (int i = point; i < c1.getAssignments().size(); i++) {
            LectureAssignment temp = c1.getAssignments().get(i);
            c1.getAssignments().set(i, c2.getAssignments().get(i));
            c2.getAssignments().set(i, temp);
        }
    }

    // Mutation respecting rules
    private void mutate(Chromosome chrom) {
        for (LectureAssignment la : chrom.getAssignments()) {

            if (rand.nextDouble() < MUTATION_RATE) {

                int day = rand.nextInt(fitnessFunction.daysPerWeek);
                int slot;

                if ("LAB".equalsIgnoreCase(la.getType()) || "TUT".equalsIgnoreCase(la.getType())) {
                    // Ensure LAB/TUT occupies 2 consecutive slots
                    do {
                        slot = rand.nextInt(fitnessFunction.slotsPerDay - 1);
                    } while (slot == fitnessFunction.lunchSlotIndex - 1 || slot == fitnessFunction.lunchSlotIndex);
                    la.setDuration("LAB".equalsIgnoreCase(la.getType()) ? 2 : 1);
                } else {
                    // LEC normal slot, avoid lunch
                    do {
                        slot = rand.nextInt(fitnessFunction.slotsPerDay);
                    } while (slot == fitnessFunction.lunchSlotIndex);
                    la.setDuration(1);
                }

                la.setDayIndex(day);
                la.setSlotIndex(slot);
            }
        }

        // After mutation, fix TUT pairing
        fixTUTPairs(chrom);
    }

    // Ensure TUT assignments for same batch/day occupy consecutive slots
    private void fixTUTPairs(Chromosome chrom) {
        Map<String, List<LectureAssignment>> tutMap = new HashMap<>();
        for (LectureAssignment la : chrom.getAssignments()) {
            if ("TUT".equalsIgnoreCase(la.getType())) {
                String key = la.getBatch().getId() + "-" + la.getDayIndex();
                tutMap.computeIfAbsent(key, k -> new ArrayList<>()).add(la);
            }
        }

        for (List<LectureAssignment> pair : tutMap.values()) {
            if (pair.size() == 1) continue;
            pair.sort(Comparator.comparingInt(LectureAssignment::getSlotIndex));
            // assign consecutive slots
            int start = pair.get(0).getSlotIndex();
            for (int i = 0; i < pair.size(); i++) {
                pair.get(i).setSlotIndex(start + i);
            }
        }
    }
}
