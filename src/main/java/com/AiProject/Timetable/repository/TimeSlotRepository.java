package com.AiProject.Timetable.repository;

import com.AiProject.Timetable.entity.TimeSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface TimeSlotRepository extends JpaRepository<TimeSlot, Long> {

    
}