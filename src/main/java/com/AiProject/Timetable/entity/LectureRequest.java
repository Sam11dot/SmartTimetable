package com.AiProject.Timetable.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "lecture_requests")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class LectureRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Link to Subject entity
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subject_id")
    private Subject subject;

    @Column(name = "subject_id", insertable = false, updatable = false)
    private Long subjectId;

    // Link to Teacher entity
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "teacher_id")
    private Teacher teacher;

    @Column(name = "teacher_id", insertable = false, updatable = false)
    private Long teacherId;

    private String requiredRoomType; // LAB / LEC / TUT
    private String batch;
    private Integer durationHours;
    private Integer totalWeeklyHours;

    private Integer dayIndex;
    private Integer slotIndex;
    private Long assignedClassroomId;

    // --------------------------
    // New fields for filtering
    // --------------------------
    @Column(name = "department_id")
    private Long departmentId;

    @Column(name = "year_id")
    private Long yearId;

    @Column(name = "division_id")
    private Long divisionId;

    // --------------------------
    // Constructors
    // --------------------------
    public LectureRequest() {}

    // Constructor including all important fields
    public LectureRequest(Long subjectId, Long teacherId, String requiredRoomType,
                          String batch, Integer durationHours, Integer totalWeeklyHours,
                          Long departmentId, Long yearId, Long divisionId) {
        this.subjectId = subjectId;
        this.teacherId = teacherId;
        this.requiredRoomType = requiredRoomType;
        this.batch = batch;
        this.durationHours = durationHours;
        this.totalWeeklyHours = totalWeeklyHours;
        this.departmentId = departmentId;
        this.yearId = yearId;
        this.divisionId = divisionId;
    }

    // --------------------------
    // Getters & Setters
    // --------------------------
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Subject getSubject() { return subject; }
    public void setSubject(Subject subject) { this.subject = subject; }

    public Long getSubjectId() { return subjectId; }
    public void setSubjectId(Long subjectId) { this.subjectId = subjectId; }

    public Teacher getTeacher() { return teacher; }
    public void setTeacher(Teacher teacher) { this.teacher = teacher; }

    public Long getTeacherId() { return teacherId; }
    public void setTeacherId(Long teacherId) { this.teacherId = teacherId; }

    public String getRequiredRoomType() { return requiredRoomType; }
    public void setRequiredRoomType(String requiredRoomType) { this.requiredRoomType = requiredRoomType; }

    public String getBatch() { return batch; }
    public void setBatch(String batch) { this.batch = batch; }

    public Integer getDurationHours() { return durationHours; }
    public void setDurationHours(Integer durationHours) { this.durationHours = durationHours; }

    public Integer getTotalWeeklyHours() { return totalWeeklyHours; }
    public void setTotalWeeklyHours(Integer totalWeeklyHours) { this.totalWeeklyHours = totalWeeklyHours; }

    public Integer getDayIndex() { return dayIndex; }
    public void setDayIndex(Integer dayIndex) { this.dayIndex = dayIndex; }

    public Integer getSlotIndex() { return slotIndex; }
    public void setSlotIndex(Integer slotIndex) { this.slotIndex = slotIndex; }

    public Long getAssignedClassroomId() { return assignedClassroomId; }
    public void setAssignedClassroomId(Long assignedClassroomId) { this.assignedClassroomId = assignedClassroomId; }

    public Long getDepartmentId() { return departmentId; }
    public void setDepartmentId(Long departmentId) { this.departmentId = departmentId; }

    public Long getYearId() { return yearId; }
    public void setYearId(Long yearId) { this.yearId = yearId; }

    public Long getDivisionId() { return divisionId; }
    public void setDivisionId(Long divisionId) { this.divisionId = divisionId; }
}
