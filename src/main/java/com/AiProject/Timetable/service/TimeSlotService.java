package com.AiProject.Timetable.service;

import com.AiProject.Timetable.entity.TimeSlot;
import com.AiProject.Timetable.repository.TimeSlotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TimeSlotService {

    @Autowired
    private TimeSlotRepository timeSlotRepo;

    public List<TimeSlot> getAllTimeSlots() {
        return timeSlotRepo.findAll();
    }

    public TimeSlot getTimeSlotById(Long id) {
        return timeSlotRepo.findById(id).orElse(null);
    }

    public TimeSlot saveTimeSlot(TimeSlot timeSlot) {
        return timeSlotRepo.save(timeSlot);
    }

    public void deleteTimeSlot(Long id) {
        timeSlotRepo.deleteById(id);
    }
}
