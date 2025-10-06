package com.AiProject.Timetable.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "batches")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Batch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String batchName; // Batch1, Batch2, Batch3

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "division_id", nullable = true)
    private Division division;

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
   public String getBatchName() { return batchName; } 
    public void setBatchName(String batchName) { this.batchName = batchName; }

    public Division getDivision() { return division; }
    public void setDivision(Division division) { this.division = division; }
}
