/*package com.AiProject.Timetable.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "years")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Year {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToOne
    @JoinColumn(name = "department_id")
    @JsonIgnoreProperties("years") // avoid circular reference
    private Department department;

    @OneToMany(mappedBy = "year", cascade = CascadeType.ALL, orphanRemoval = false)
    @JsonIgnoreProperties("year")
    private List<Division> divisions = new ArrayList<>();

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }

    public List<Division> getDivisions() { return divisions; }
    public void setDivisions(List<Division> divisions) { this.divisions = divisions; }
    public String getYearLabel() {
        
        throw new UnsupportedOperationException("Unimplemented method 'getYearLabel'");
    }
    public void setYearLabel(String yearLabel) {
      
        throw new UnsupportedOperationException("Unimplemented method 'setYearLabel'");
    }
}
 */
package com.AiProject.Timetable.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "years")
public class Year {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String yearLabel; // FY, SY, TY, BTECH

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="department_id")
    @JsonIgnoreProperties({"years"}) // avoid infinite recursion
    private Department department;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getYearLabel() { return yearLabel; }
    public void setYearLabel(String yearLabel) { this.yearLabel = yearLabel; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
}
