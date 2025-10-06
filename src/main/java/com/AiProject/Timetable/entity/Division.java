/*package com.AiProject.Timetable.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "divisions")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Division {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; // A, B, etc.

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "year_id", nullable = true)
    private Year year;

    @OneToMany(mappedBy = "division", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Batch> batches = new ArrayList<>();

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Year getYear() { return year; }
    public void setYear(Year year) { this.year = year; }

    public List<Batch> getBatches() { return batches; }
    public void setBatches(List<Batch> batches) { this.batches = batches; }
}*/
package com.AiProject.Timetable.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;

@Entity
@Table(name = "divisions")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Division {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String divisionName;

    @ManyToOne
    @JoinColumn(name = "year_id")
    private Year year;

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDivisionName() { return divisionName; }
    public void setDivisionName(String divisionName) { this.divisionName = divisionName; }
    public Year getYear() { return year; }
    public void setYear(Year year) { this.year = year; }
}

