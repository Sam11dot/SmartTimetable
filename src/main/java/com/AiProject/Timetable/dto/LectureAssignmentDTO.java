package com.AiProject.Timetable.dto;

import com.AiProject.Timetable.entity.LectureAssignment;

public class LectureAssignmentDTO {

    private Long id;
    private Long teacherId;
    private Long subjectId;
    private Long divisionId;
    private Long batchId;
    private Long departmentId;
    private Long yearId;

    private String teacherName;
    private String subjectName;
    private String divisionName;
    private String batchName;
    private String departmentName;
    private String yearLabel;
    private String classroomName; // NEW FIELD

    private String type;
    private int duration;
    private Integer dayIndex;
    private Integer slotIndex;
    private Long assignedClassroomId;

    // -------------------- Default constructor --------------------
    public LectureAssignmentDTO() {}

    // -------------------- Full constructor with classroom --------------------
    public LectureAssignmentDTO(LectureAssignment la, String classroomName) {
        this.id = la.getId();
        this.teacherId = la.getTeacher() != null ? la.getTeacher().getId() : null;
        this.subjectId = la.getSubject() != null ? la.getSubject().getId() : null;
        this.divisionId = la.getDivision() != null ? la.getDivision().getId() : null;
        this.batchId = la.getBatch() != null ? la.getBatch().getId() : null;
        this.departmentId = la.getDepartment() != null ? la.getDepartment().getId() : null;
        this.yearId = la.getYear() != null ? la.getYear().getId() : null;

        this.teacherName = la.getTeacher() != null ? la.getTeacher().getName() : "-";
        this.subjectName = la.getSubject() != null ? la.getSubject().getName() : "-";
        this.divisionName = la.getDivision() != null ? la.getDivision().getDivisionName() : "-";
        this.batchName = la.getBatch() != null ? la.getBatch().getBatchName() : "-";
        this.departmentName = la.getDepartment() != null ? la.getDepartment().getName() : "-";
        this.yearLabel = la.getYear() != null ? la.getYear().getYearLabel() : "-";

        this.classroomName = classroomName != null ? classroomName : "TBD"; // assign classroom
        this.type = la.getType();
        this.duration = la.getDuration();
        this.dayIndex = la.getDayIndex();
        this.slotIndex = la.getSlotIndex();
        this.assignedClassroomId = la.getAssignedClassroomId();
    }

    // -------------------- Getters & Setters --------------------
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getTeacherId() { return teacherId; }
    public void setTeacherId(Long teacherId) { this.teacherId = teacherId; }

    public Long getSubjectId() { return subjectId; }
    public void setSubjectId(Long subjectId) { this.subjectId = subjectId; }

    public Long getDivisionId() { return divisionId; }
    public void setDivisionId(Long divisionId) { this.divisionId = divisionId; }

    public Long getBatchId() { return batchId; }
    public void setBatchId(Long batchId) { this.batchId = batchId; }

    public Long getDepartmentId() { return departmentId; }
    public void setDepartmentId(Long departmentId) { this.departmentId = departmentId; }

    public Long getYearId() { return yearId; }
    public void setYearId(Long yearId) { this.yearId = yearId; }

    public String getTeacherName() { return teacherName; }
    public void setTeacherName(String teacherName) { this.teacherName = teacherName; }

    public String getSubjectName() { return subjectName; }
    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }

    public String getDivisionName() { return divisionName; }
    public void setDivisionName(String divisionName) { this.divisionName = divisionName; }

    public String getBatchName() { return batchName; }
    public void setBatchName(String batchName) { this.batchName = batchName; }

    public String getDepartmentName() { return departmentName; }
    public void setDepartmentName(String departmentName) { this.departmentName = departmentName; }

    public String getYearLabel() { return yearLabel; }
    public void setYearLabel(String yearLabel) { this.yearLabel = yearLabel; }

    public String getClassroomName() { return classroomName; }
    public void setClassroomName(String classroomName) { this.classroomName = classroomName; }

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
