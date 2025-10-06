package com.AiProject.Timetable.controller;

import com.AiProject.Timetable.entity.TimeSlot;
import com.AiProject.Timetable.service.TimeSlotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/timeslots")

public class TimeSlotController {

    @Autowired
    private TimeSlotService timeSlotService;

    @GetMapping
    public List<TimeSlot> getAllTimeSlots() {
        return timeSlotService.getAllTimeSlots();
    }

    @GetMapping("/{id}")
    public TimeSlot getTimeSlotById(@PathVariable Long id) {
        return timeSlotService.getTimeSlotById(id);
    }

    @PostMapping
    public TimeSlot createTimeSlot(@RequestBody TimeSlot timeSlot) {
        return timeSlotService.saveTimeSlot(timeSlot);
    }

    @PutMapping("/{id}")
    public TimeSlot updateTimeSlot(@PathVariable Long id, @RequestBody TimeSlot timeSlot) {
        TimeSlot existing = timeSlotService.getTimeSlotById(id);
        if(existing != null){
            existing.setDay(timeSlot.getDay());
            existing.setStartTime(timeSlot.getStartTime());
            existing.setEndTime(timeSlot.getEndTime());
            return timeSlotService.saveTimeSlot(existing);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteTimeSlot(@PathVariable Long id) {
        timeSlotService.deleteTimeSlot(id);
        return "TimeSlot deleted successfully";
    }
}
