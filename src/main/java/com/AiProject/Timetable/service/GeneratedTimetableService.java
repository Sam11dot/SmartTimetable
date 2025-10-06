package com.AiProject.Timetable.service;

import com.AiProject.Timetable.dto.LectureAssignmentDTO;
import com.AiProject.Timetable.entity.Batch;
import com.AiProject.Timetable.entity.Classroom;
import com.AiProject.Timetable.entity.GeneratedTimetable;
import com.AiProject.Timetable.entity.LectureAssignment;
import com.AiProject.Timetable.repository.ClassroomRepository;
import com.AiProject.Timetable.repository.GeneratedTimetableRepository;
import com.AiProject.Timetable.repository.LectureAssignmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class GeneratedTimetableService {

    @Autowired
    private LectureAssignmentRepository lectureAssignmentRepository;

    @Autowired
    private GeneratedTimetableRepository generatedTimetableRepository;

    @Autowired
    private ClassroomRepository classroomRepository;

    private static final int TOTAL_DAYS = 5; // Mon-Fri
    private static final int TOTAL_SLOTS = 7; // 8-15 hours
    private static final int LUNCH_SLOT = 3; // 11-12

    public List<LectureAssignmentDTO> generateTimetable(Long divisionId) {
        try {
            List<LectureAssignment> all = lectureAssignmentRepository.findAssignmentsByDivisionId(divisionId);
            if (all == null || all.isEmpty()) return Collections.emptyList();

            LectureAssignment first = all.get(0);
            Long departmentId = first.getDepartment() != null ? first.getDepartment().getId() : null;
            Long yearId = first.getYear() != null ? first.getYear().getId() : null;
            String departmentName = first.getDepartment() != null ? first.getDepartment().getName() : "";
            String yearLabel = first.getYear() != null ? first.getYear().getYearLabel() : "";
            String divisionName = first.getDivision() != null ? first.getDivision().getDivisionName() : "";

            // --- classify ---
            List<LectureAssignment> labs = all.stream()
                    .filter(a -> "LAB".equalsIgnoreCase(a.getType()) && a.getBatch() != null)
                    .collect(Collectors.toList());

            List<LectureAssignment> tuts = all.stream()
                    .filter(a -> "TUT".equalsIgnoreCase(a.getType()) && a.getBatch() != null)
                    .collect(Collectors.toList());

            List<LectureAssignment> lecs = all.stream()
                    .filter(a -> "LEC".equalsIgnoreCase(a.getType()))
                    .collect(Collectors.toList());

            // --- batches ---
            Set<String> batchSet = new HashSet<>();
            Map<String, Batch> batchMap = new HashMap<>();
            for (LectureAssignment la : labs) {
                if (la.getBatch() != null) {
                    batchSet.add(la.getBatch().getBatchName());
                    batchMap.put(la.getBatch().getBatchName(), la.getBatch());
                }
            }
            for (LectureAssignment la : tuts) {
                if (la.getBatch() != null) {
                    batchSet.add(la.getBatch().getBatchName());
                    batchMap.put(la.getBatch().getBatchName(), la.getBatch());
                }
            }
            List<String> batches = new ArrayList<>(batchSet);
            Collections.sort(batches);

            // --- rooms ---
            List<Classroom> lecRooms = classroomRepository.findAll().stream()
                    .filter(c -> "LEC".equalsIgnoreCase(c.getType()))
                    .collect(Collectors.toList());
            List<Classroom> labRooms = classroomRepository.findAll().stream()
                    .filter(c -> "LAB".equalsIgnoreCase(c.getType()))
                    .collect(Collectors.toList());
            List<Classroom> tutRooms = classroomRepository.findAll().stream()
                    .filter(c -> "TUT".equalsIgnoreCase(c.getType()))
                    .collect(Collectors.toList());

            // --- grids ---
            Map<String, LectureAssignment[][]> batchGrid = new HashMap<>();
            for (String b : batches) batchGrid.put(b, new LectureAssignment[TOTAL_DAYS][TOTAL_SLOTS]);

            List<LectureAssignment> scheduled = new ArrayList<>();
            Random rnd = new Random();

            // --- track assigned LAB/TUT subjects per batch ---
            Map<String, Set<String>> assignedLabSubjects = new HashMap<>();
            Map<String, Set<String>> assignedTutSubjects = new HashMap<>();
            for (String b : batches) {
                assignedLabSubjects.put(b, new HashSet<>());
                assignedTutSubjects.put(b, new HashSet<>());
            }

            // --- schedule per day ---
            for (int day = 0; day < TOTAL_DAYS; day++) {
                List<Integer> possibleStarts = new ArrayList<>();
                for (int i = 0; i < TOTAL_SLOTS - 1; i++)
                    if (i != LUNCH_SLOT && i + 1 != LUNCH_SLOT) possibleStarts.add(i);
                if (possibleStarts.isEmpty()) continue;
                Collections.shuffle(possibleStarts);
                final int slotA = possibleStarts.get(0);
                final int slotB = slotA + 1;

                Set<String> usedSubjectsThisSlot = new HashSet<>();

                for (String batch : batches) {
                    Batch batchObj = batchMap.get(batch);

                    // --- LAB scheduling unchanged ---
                    List<LectureAssignment> labOptions = labs.stream()
                            .filter(l -> l.getBatch().getBatchName().equals(batch))
                            .filter(l -> !assignedLabSubjects.get(batch).contains(l.getSubject().getName()))
                            .filter(l -> !usedSubjectsThisSlot.contains(l.getSubject().getName()))
                            .collect(Collectors.toList());

                    if (!labOptions.isEmpty()) {
                        LectureAssignment pick = labOptions.get(rnd.nextInt(labOptions.size()));
                        assignedLabSubjects.get(batch).add(pick.getSubject().getName());

                        Classroom room = labRooms.get(rnd.nextInt(labRooms.size()));
                        while (isClassroomBusy(scheduled, room.getId(), day, slotA, slotB)) {
                            room = labRooms.get(rnd.nextInt(labRooms.size()));
                        }
                        if (isTeacherBusy(scheduled, pick.getTeacher().getId(), day, slotA, slotB)) continue;

                        for (int s : new int[]{slotA, slotB}) {
                            LectureAssignment copy = new LectureAssignment();
                            copy.setBatch(batchObj);
                            copy.setSubject(pick.getSubject());
                            copy.setTeacher(pick.getTeacher());
                            copy.setType("LAB");
                            copy.setDuration(2);
                            copy.setDayIndex(day);
                            copy.setSlotIndex(s);
                            copy.setAssignedClassroomId(room.getId());
                            batchGrid.get(batch)[day][s] = copy;
                            scheduled.add(copy);
                        }
                        usedSubjectsThisSlot.add(pick.getSubject().getName());
                    } else {
                        // --- TUT scheduling strictly 2-hour in same TUT room ---
                        List<LectureAssignment> tutOptions = tuts.stream()
                                .filter(t -> t.getBatch().getBatchName().equals(batch))
                                .filter(t -> !assignedTutSubjects.get(batch).contains(t.getSubject().getName()))
                                .filter(t -> !usedSubjectsThisSlot.contains(t.getSubject().getName()))
                                .collect(Collectors.toList());

                        if (tutOptions.size() >= 2) {
                            LectureAssignment tutPick1 = tutOptions.get(0);
                            LectureAssignment tutPick2 = tutOptions.get(1);

                            Classroom room = pickFreeTutRoom(tutRooms, scheduled, day, slotA, slotB);
                            if (room == null) continue; // skip if no free room

                            // Teacher conflict checks
                            if (!isTeacherFree(tutPick1.getTeacher().getId(), scheduled, day, slotA, slotB)) continue;
                            if (!isTeacherFree(tutPick2.getTeacher().getId(), scheduled, day, slotA, slotB)) continue;

                            LectureAssignment copyTut1 = new LectureAssignment();
                            copyTut1.setBatch(batchObj);
                            copyTut1.setSubject(tutPick1.getSubject());
                            copyTut1.setTeacher(tutPick1.getTeacher());
                            copyTut1.setType("TUT");
                            copyTut1.setDuration(1);
                            copyTut1.setDayIndex(day);
                            copyTut1.setSlotIndex(slotA);
                            copyTut1.setAssignedClassroomId(room.getId());
                            batchGrid.get(batch)[day][slotA] = copyTut1;
                            scheduled.add(copyTut1);
                            assignedTutSubjects.get(batch).add(tutPick1.getSubject().getName());

                            LectureAssignment copyTut2 = new LectureAssignment();
                            copyTut2.setBatch(batchObj);
                            copyTut2.setSubject(tutPick2.getSubject());
                            copyTut2.setTeacher(tutPick2.getTeacher());
                            copyTut2.setType("TUT");
                            copyTut2.setDuration(1);
                            copyTut2.setDayIndex(day);
                            copyTut2.setSlotIndex(slotB);
                            copyTut2.setAssignedClassroomId(room.getId());
                            batchGrid.get(batch)[day][slotB] = copyTut2;
                            scheduled.add(copyTut2);
                            assignedTutSubjects.get(batch).add(tutPick2.getSubject().getName());

                            usedSubjectsThisSlot.add(tutPick1.getSubject().getName());
                            usedSubjectsThisSlot.add(tutPick2.getSubject().getName());
                        }
                    }
                }

                // --- LEC scheduling unchanged ---
                boolean labTutScheduled = !usedSubjectsThisSlot.isEmpty();
                int maxLEC = labTutScheduled ? 3 : 4;
                int lecHours = 0;
                Set<String> lecSubjectsToday = new HashSet<>();

                for (int slot = 0; slot < TOTAL_SLOTS && lecHours < maxLEC; slot++) {
                    if (slot == LUNCH_SLOT) continue;

                    boolean occupied = false;
                    for (String b : batches) {
                        if (batchGrid.get(b)[day][slot] != null) {
                            occupied = true;
                            break;
                        }
                    }
                    if (occupied) continue;

                    List<LectureAssignment> availableLecs = lecs.stream()
                            .filter(l -> !lecSubjectsToday.contains(l.getSubject().getName()))
                            .collect(Collectors.toList());
                    if (availableLecs.isEmpty()) break;

                    LectureAssignment lecPick = availableLecs.get(rnd.nextInt(availableLecs.size()));
                    LectureAssignment lecCopy = new LectureAssignment();
                    lecCopy.setBatch(null);
                    lecCopy.setSubject(lecPick.getSubject());
                    lecCopy.setTeacher(lecPick.getTeacher());
                    lecCopy.setDivision(lecPick.getDivision());
                    lecCopy.setDepartment(lecPick.getDepartment());
                    lecCopy.setYear(lecPick.getYear());
                    lecCopy.setType("LEC");
                    lecCopy.setDuration(1);
                    lecCopy.setDayIndex(day);
                    lecCopy.setSlotIndex(slot);
                    lecCopy.setAssignedClassroomId(lecRooms.get(rnd.nextInt(lecRooms.size())).getId());

                    for (String b : batches) batchGrid.get(b)[day][slot] = lecCopy;
                    scheduled.add(lecCopy);

                    lecSubjectsToday.add(lecPick.getSubject().getName());
                    lecHours++;
                }
            }

            // --- Save timetable ---
            GeneratedTimetable gt = new GeneratedTimetable();
            gt.setDepartmentId(departmentId);
            gt.setYearId(yearId);
            gt.setDivisionId(divisionId);
            gt.setDepartmentName(departmentName);
            gt.setYearLabel(yearLabel);
            gt.setDivisionName(divisionName);
            gt.setAssignments(scheduled.stream().map(this::mapToDto).collect(Collectors.toList()));
            gt.setGenerationDate(LocalDateTime.now());
            generatedTimetableRepository.save(gt);

            return scheduled.stream().map(this::mapToDto).collect(Collectors.toList());

        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    private LectureAssignmentDTO mapToDto(LectureAssignment la) {
        String classroomName = "TBD";
        if (la.getAssignedClassroomId() != null) {
            classroomName = classroomRepository.findById(la.getAssignedClassroomId())
                    .map(c -> c.getRoomNumber()).orElse("TBD");
        }
        return new LectureAssignmentDTO(la, classroomName);
    }

    public List<LectureAssignmentDTO> getLatestTimetable(Long divisionId) {
        return generatedTimetableRepository.findTopByDivisionIdOrderByGenerationDateDesc(divisionId)
                .map(GeneratedTimetable::getAssignments)
                .orElse(Collections.emptyList());
    }

// --- Strict classroom check for any slot ---
private boolean isClassroomBusy(List<LectureAssignment> scheduled, Long roomId, int day, int slotA, int slotB) {
    for (LectureAssignment la : scheduled) {
        if (la.getDayIndex() == day && la.getAssignedClassroomId() != null && la.getAssignedClassroomId().equals(roomId)) {
            // if any slot overlaps, room is busy
            if (la.getSlotIndex() == slotA || la.getSlotIndex() == slotB) return true;
        }
    }
    return false;
}

// --- Strict teacher check for any slot ---
private boolean isTeacherBusy(List<LectureAssignment> scheduled, Long teacherId, int day, int slotA, int slotB) {
    for (LectureAssignment la : scheduled) {
        if (la.getDayIndex() == day && la.getTeacher() != null && la.getTeacher().getId().equals(teacherId)) {
            if (la.getSlotIndex() == slotA || la.getSlotIndex() == slotB) return true;
        }
    }
    return false;
}

// --- Pick a free TUT room for 2 continuous slots strictly ---
private Classroom pickFreeTutRoom(List<Classroom> tutRooms, List<LectureAssignment> scheduled, int day, int slotA, int slotB) {
    for (Classroom room : tutRooms) {
        boolean busy = false;
        for (LectureAssignment la : scheduled) {
            if (la.getAssignedClassroomId() != null && la.getAssignedClassroomId().equals(room.getId()) && la.getDayIndex() == day) {
                if (la.getSlotIndex() == slotA || la.getSlotIndex() == slotB) {
                    busy = true;
                    break;
                }
            }
        }
        if (!busy) return room;
    }
    return null;
}

// --- Check if teacher is free for required slots strictly ---
private boolean isTeacherFree(Long teacherId, List<LectureAssignment> scheduled, int day, int slotA, int slotB) {
    for (LectureAssignment la : scheduled) {
        if (la.getTeacher() != null && la.getTeacher().getId().equals(teacherId) && la.getDayIndex() == day) {
            if (la.getSlotIndex() == slotA || la.getSlotIndex() == slotB) return false;
        }
    }
    return true;
}


}
