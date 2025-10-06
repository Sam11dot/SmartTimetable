/*package com.AiProject.Timetable.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "lecture_assignments")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class LectureAssignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Assuming Teacher and Subject are required (though marked optional=true in code, 
    // the UI marks them as required, and they are essential for an assignment)
    @ManyToOne(optional = true)
    @JoinColumn(name = "teacher_id", nullable = true)
    private Teacher teacher;

    @ManyToOne(optional = true)
    @JoinColumn(name = "subject_id", nullable = true)
    private Subject subject;

    @ManyToOne(optional = true)
    @JoinColumn(name = "division_id", nullable = true)
    private Division division;

    // Batch is optional (nullable = true)
    @ManyToOne(optional = true)
    @JoinColumn(name = "batch_id", nullable = true)
    private Batch batch;
    
    // You may also want a field for the type (LEC, LAB, TUT) if you save it in the entity
     private String type; 
    
    public String getType() {
        return type;
    }
     public void setType(String type) {
         this.type = type;
     }
    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Teacher getTeacher() { return teacher; }
    public void setTeacher(Teacher teacher) { this.teacher = teacher; }

    public Subject getSubject() { return subject; }
    public void setSubject(Subject subject) { this.subject = subject; }

    public Division getDivision() { return division; }
    public void setDivision(Division division) { this.division = division; }

    public Batch getBatch() { return batch; }
    public void setBatch(Batch batch) { this.batch = batch; }
    

}

package com.AiProject.Timetable.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "lecture_assignments")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class LectureAssignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // --- Input Fields (Requirements) ---
    @ManyToOne(optional = true)
    @JoinColumn(name = "teacher_id", nullable = true)
    private Teacher teacher;

    @ManyToOne(optional = true)
    @JoinColumn(name = "subject_id", nullable = true)
    private Subject subject;

    @ManyToOne(optional = true)
    @JoinColumn(name = "division_id", nullable = true)
    private Division division;

    @ManyToOne(optional = true)
    @JoinColumn(name = "batch_id", nullable = true)
    private Batch batch;

    private String type; // LEC, LAB, TUT
    private int duration; // Total hours required per week
    
    // --- Output Fields (GA Result - Stored directly in the entity) ---
    // NOTE: Each persisted LectureAssignment entity or its GA copy will represent ONE scheduled hour.
    
    @ManyToOne(optional = true)
    @JoinColumn(name = "scheduled_timeslot_id", nullable = true)
    private TimeSlot scheduledTimeSlot;

    @ManyToOne(optional = true)
    @JoinColumn(name = "scheduled_classroom_id", nullable = true)
    private Classroom scheduledClassroom;
    
    // Day Index (0=Mon, 1=Tue, ..., used by GA/UI for sorting)
    private Integer scheduledDayIndex; 

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Teacher getTeacher() { return teacher; }
    public void setTeacher(Teacher teacher) { this.teacher = teacher; }

    public Subject getSubject() { return subject; }
    public void setSubject(Subject subject) { this.subject = subject; }

    public Division getDivision() { return division; }
    public void setDivision(Division division) { this.division = division; }

    public Batch getBatch() { return batch; }
    public void setBatch(Batch batch) { this.batch = batch; }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public TimeSlot getScheduledTimeSlot() { return scheduledTimeSlot; }
    public void setScheduledTimeSlot(TimeSlot scheduledTimeSlot) { this.scheduledTimeSlot = scheduledTimeSlot; }

    public Classroom getScheduledClassroom() { return scheduledClassroom; }
    public void setScheduledClassroom(Classroom scheduledClassroom) { this.scheduledClassroom = scheduledClassroom; }

    public Integer getScheduledDayIndex() { return scheduledDayIndex; }
    public void setScheduledDayIndex(Integer scheduledDayIndex) { this.scheduledDayIndex = scheduledDayIndex; }
}/*
 * 
 */
/*package com.AiProject.Timetable.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "lecture_assignments")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class LectureAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // --- Input Fields ---
    @ManyToOne(optional = true)
    @JoinColumn(name = "teacher_id", nullable = true)
    private Teacher teacher;

    @ManyToOne(optional = true)
    @JoinColumn(name = "subject_id", nullable = true)
    private Subject subject;

    @ManyToOne(optional = true)
    @JoinColumn(name = "division_id", nullable = true)
    private Division division;

    @ManyToOne(optional = true)
    @JoinColumn(name = "batch_id", nullable = true)
    private Batch batch;

    @ManyToOne(optional = true)
    @JoinColumn(name = "department_id", nullable = true)
    private Department department;

    @ManyToOne(optional = true)
    @JoinColumn(name = "year_id", nullable = true)
    private Year year;

    private String type;       // LEC, LAB, TUT
    private int duration;      // 1 = lecture, 2 = lab

    // --- Output Fields (Scheduled by GA) ---
    private Integer dayIndex;   // 0=Mon, 1=Tue, ...
    private Integer slotIndex;  // 0-based index for TimeSlot
    private Long assignedClassroomId;

    // --- Getters & Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Teacher getTeacher() { return teacher; }
    public void setTeacher(Teacher teacher) { this.teacher = teacher; }

    public Subject getSubject() { return subject; }
    public void setSubject(Subject subject) { this.subject = subject; }

    public Division getDivision() { return division; }
    public void setDivision(Division division) { this.division = division; }

    public Batch getBatch() { return batch; }
    public void setBatch(Batch batch) { this.batch = batch; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }

    public Year getYear() { return year; }
    public void setYear(Year year) { this.year = year; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public Integer getDayIndex() { return dayIndex; }
    public void setDayIndex(Integer dayIndex) { this.dayIndex = dayIndex; }

    public Integer getSlotIndex() { return slotIndex; }
    public void setSlotIndex(Integer slotIndex) { this.slotIndex = slotIndex; }

    public Long getAssignedClassroomId() { return assignedClassroomId; }
    public void setAssignedClassroomId(Long assignedClassroomId) { this.assignedClassroomId = assignedClassroomId; }
}
/* */
package com.AiProject.Timetable.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "lecture_assignments")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class LectureAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // --- Input Fields ---
    @ManyToOne(optional = true)
    @JoinColumn(name = "teacher_id", nullable = true)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "lectureAssignments"})
    private Teacher teacher;

    @ManyToOne(optional = true)
    @JoinColumn(name = "subject_id", nullable = true)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "lectureAssignments"})
    private Subject subject;

    @ManyToOne(optional = true)
    @JoinColumn(name = "division_id", nullable = true)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "lectureAssignments"})
    private Division division;

    @ManyToOne(optional = true)
    @JoinColumn(name = "batch_id", nullable = true)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "lectureAssignments"})
    private Batch batch;

    @ManyToOne(optional = true)
    @JoinColumn(name = "department_id", nullable = true)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "lectureAssignments"})
    private Department department;

    @ManyToOne(optional = true)
    @JoinColumn(name = "year_id", nullable = true)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "lectureAssignments"})
    private Year year;

    private String type;       // LEC, LAB, TUT
    private int duration;      // 1 = lecture, 2 = lab

    // --- Output Fields (Scheduled by GA) ---
    private Integer dayIndex;   // 0=Mon, 1=Tue, ...
    private Integer slotIndex;  // 0-based index for TimeSlot
    private Long assignedClassroomId;

    // --- Getters & Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Teacher getTeacher() { return teacher; }
    public void setTeacher(Teacher teacher) { this.teacher = teacher; }

    public Subject getSubject() { return subject; }
    public void setSubject(Subject subject) { this.subject = subject; }

    public Division getDivision() { return division; }
    public void setDivision(Division division) { this.division = division; }

    public Batch getBatch() { return batch; }
    public void setBatch(Batch batch) { this.batch = batch; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }

    public Year getYear() { return year; }
    public void setYear(Year year) { this.year = year; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public Integer getDayIndex() { return dayIndex; }
    public void setDayIndex(Integer dayIndex) { this.dayIndex = dayIndex; }

    public Integer getSlotIndex() { return slotIndex; }
    public void setSlotIndex(Integer slotIndex) { this.slotIndex = slotIndex; }

    public Long getAssignedClassroomId() { return assignedClassroomId; }
    public void setAssignedClassroomId(Long assignedClassroomId) { this.assignedClassroomId = assignedClassroomId; }
}
