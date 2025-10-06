/*package com.AiProject.Timetable.service;

import com.AiProject.Timetable.entity.Division;
import com.AiProject.Timetable.repository.DivisionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DivisionService {

    @Autowired
    private DivisionRepository divisionRepo;

    public List<Division> getAllDivisions() {
        return divisionRepo.findAll();
    }

    public List<Division> getDivisionsByYear(Long yearId) {
        return divisionRepo.findByYearId(yearId);
    }

    public Division getDivisionById(Long id) {
        return divisionRepo.findById(id).orElse(null);
    }

    public Division saveDivision(Division division) {
        return divisionRepo.save(division);
    }

    public void deleteDivision(Long id) {
        divisionRepo.deleteById(id);
    }
}
*/
/*package com.AiProject.Timetable.service;

import com.AiProject.Timetable.entity.Division;
import com.AiProject.Timetable.entity.Year;
import com.AiProject.Timetable.repository.DivisionRepository;
import com.AiProject.Timetable.repository.YearRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DivisionService {

    private final DivisionRepository divisionRepository;
    private final YearRepository yearRepository;

    public DivisionService(DivisionRepository divisionRepository, YearRepository yearRepository) {
        this.divisionRepository = divisionRepository;
        this.yearRepository = yearRepository;
    }

    public List<Division> getAllDivisions() {
        return divisionRepository.findAll();
    }

    public Division saveDivision(Division division) {
        Long yearId = division.getYear().getId();
        Year year = yearRepository.findById(yearId)
                .orElseThrow(() -> new RuntimeException("Year not found with id " + yearId));
        division.setYear(year);
        return divisionRepository.save(division);
    }

    public void deleteDivision(Long id) {
        divisionRepository.deleteById(id);
    }
}

 */
package com.AiProject.Timetable.service;

import com.AiProject.Timetable.entity.Division;
import com.AiProject.Timetable.entity.Year;
import com.AiProject.Timetable.repository.DivisionRepository;
import com.AiProject.Timetable.repository.YearRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DivisionService {

    @Autowired
    private DivisionRepository divisionRepo;

    @Autowired
    private YearRepository yearRepo;

    public Division addDivision(Division division) {
        String label = division.getYear().getYearLabel();

        Year year = yearRepo.findByYearLabel(label)
                .orElseGet(() -> {
                    Year newYear = new Year();
                    newYear.setYearLabel(label);
                    return yearRepo.save(newYear);
                });

        division.setYear(year);
        return divisionRepo.save(division);
    }

    public List<Division> getAllDivisions() {
        return divisionRepo.findAll();
    }

    public void deleteDivision(Long id) {
        divisionRepo.deleteById(id);
    }
}
