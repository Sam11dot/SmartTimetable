/*package com.AiProject.Timetable.controller;

import com.AiProject.Timetable.entity.Division;
import com.AiProject.Timetable.service.DivisionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/divisions")

public class DivisionController {

    @Autowired
    private DivisionService divisionService;

    @GetMapping
    public List<Division> getAllDivisions() {
        return divisionService.getAllDivisions();
    }

    @GetMapping("/year/{yearId}")
    public List<Division> getDivisionsByYear(@PathVariable Long yearId) {
        return divisionService.getDivisionsByYear(yearId);
    }

    @GetMapping("/{id}")
    public Division getDivisionById(@PathVariable Long id) {
        return divisionService.getDivisionById(id);
    }

    @PostMapping
    public Division createDivision(@RequestBody Division division) {
        return divisionService.saveDivision(division);
    }

    @PutMapping("/{id}")
    public Division updateDivision(@PathVariable Long id, @RequestBody Division division) {
        Division existing = divisionService.getDivisionById(id);
        if(existing != null){
            existing.setName(division.getName());
            existing.setYear(division.getYear());
            return divisionService.saveDivision(existing);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteDivision(@PathVariable Long id) {
        divisionService.deleteDivision(id);
        return "Division deleted successfully";
    }
}
*//*package com.AiProject.Timetable.controller;

import com.AiProject.Timetable.entity.Division;
import com.AiProject.Timetable.service.DivisionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/divisions")
public class DivisionController {

    @Autowired
    private DivisionService divisionService;

    @GetMapping
    public List<Division> getAllDivisions() {
        return divisionService.getAllDivisions();
    }

    @PostMapping
    public Division createDivision(@RequestBody Division division) {
        return divisionService.saveDivision(division);
    }

    @DeleteMapping("/{id}")
    public void deleteDivision(@PathVariable Long id) {
        divisionService.deleteDivision(id);
    }
}
 */

package com.AiProject.Timetable.controller;

import com.AiProject.Timetable.entity.Division;
import com.AiProject.Timetable.service.DivisionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/divisions")

public class DivisionController {

    @Autowired
    private DivisionService divisionService;

    @GetMapping
    public List<Division> getDivisions() {
        return divisionService.getAllDivisions();
    }

    @PostMapping
    public Division addDivision(@RequestBody Division division) {
        return divisionService.addDivision(division);
    }

    @DeleteMapping("/{id}")
    public void deleteDivision(@PathVariable Long id) {
        divisionService.deleteDivision(id);
    }
}

