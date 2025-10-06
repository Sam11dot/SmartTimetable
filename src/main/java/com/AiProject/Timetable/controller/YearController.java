/*package com.AiProject.Timetable.controller;

import com.AiProject.Timetable.entity.Year;
import com.AiProject.Timetable.service.YearService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/years")

public class YearController {

    @Autowired
    private YearService yearService;

    @GetMapping
    public List<Year> getAllYears() {
        return yearService.getAllYears();
    }

    @GetMapping("/department/{departmentId}")
    public List<Year> getYearsByDepartment(@PathVariable Long departmentId) {
        return yearService.getYearsByDepartment(departmentId);
    }

    @GetMapping("/{id}")
    public Year getYearById(@PathVariable Long id) {
        return yearService.getYearById(id);
    }

    @PostMapping
    public Year createYear(@RequestBody Year year) {
        return yearService.saveYear(year);
    }

    @PutMapping("/{id}")
    public Year updateYear(@PathVariable Long id, @RequestBody Year year) {
        Year existing = yearService.getYearById(id);
        if(existing != null){
            existing.setName(year.getName());
            existing.setDepartment(year.getDepartment());
            return yearService.saveYear(existing);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteYear(@PathVariable Long id) {
        yearService.deleteYear(id);
        return "Year deleted successfully";
    }
}

*/
package com.AiProject.Timetable.controller;

import com.AiProject.Timetable.entity.Year;
import com.AiProject.Timetable.service.YearService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/years")

public class YearController {

    private final YearService service;
    public YearController(YearService service) { this.service = service; }

    @GetMapping
    public List<Year> getAll() { return service.getAll(); }

    @PostMapping
    public Year create(@RequestBody Year year) { return service.save(year); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
