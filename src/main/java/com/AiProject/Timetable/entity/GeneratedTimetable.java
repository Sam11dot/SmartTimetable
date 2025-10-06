package com.AiProject.Timetable.entity;

import com.AiProject.Timetable.dto.LectureAssignmentDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "generated_timetables")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class GeneratedTimetable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long departmentId;
    private Long yearId;
    private Long divisionId;
    private String departmentName;
    private String yearLabel;
    private String divisionName;

    @Column(columnDefinition = "TEXT")
    private String jsonData;

    private LocalDateTime generationDate;

    // ------------------- Constructors -------------------
    public GeneratedTimetable() {}

    public GeneratedTimetable(Long departmentId, Long yearId, Long divisionId,
                              String departmentName, String yearLabel, String divisionName,
                              List<LectureAssignmentDTO> assignments) {
        this.departmentId = departmentId;
        this.yearId = yearId;
        this.divisionId = divisionId;
        this.departmentName = departmentName;
        this.yearLabel = yearLabel;
        this.divisionName = divisionName;
        setAssignments(assignments); // store assignments as JSON
        this.generationDate = LocalDateTime.now();
    }

    // ------------------- Getters & Setters -------------------
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getDepartmentId() { return departmentId; }
    public void setDepartmentId(Long departmentId) { this.departmentId = departmentId; }

    public Long getYearId() { return yearId; }
    public void setYearId(Long yearId) { this.yearId = yearId; }

    public Long getDivisionId() { return divisionId; }
    public void setDivisionId(Long divisionId) { this.divisionId = divisionId; }

    public String getDepartmentName() { return departmentName; }
    public void setDepartmentName(String departmentName) { this.departmentName = departmentName; }

    public String getYearLabel() { return yearLabel; }
    public void setYearLabel(String yearLabel) { this.yearLabel = yearLabel; }

    public String getDivisionName() { return divisionName; }
    public void setDivisionName(String divisionName) { this.divisionName = divisionName; }

    public String getJsonData() { return jsonData; }
    public void setJsonData(String jsonData) { this.jsonData = jsonData; }

    public LocalDateTime getGenerationDate() { return generationDate; }
    public void setGenerationDate(LocalDateTime generationDate) { this.generationDate = generationDate; }

    // ------------------- Assignments -------------------
    public void setAssignments(List<LectureAssignmentDTO> assignments) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            this.jsonData = mapper.writeValueAsString(assignments); // store assignments as JSON
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to convert assignments to JSON", e);
        }
    }

    public List<LectureAssignmentDTO> getAssignments() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            if (this.jsonData == null || this.jsonData.isEmpty()) return null;
            return mapper.readValue(this.jsonData,
                    mapper.getTypeFactory().constructCollectionType(List.class, LectureAssignmentDTO.class));
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to parse assignments JSON", e);
        }
    }
}
