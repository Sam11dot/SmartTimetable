/*package com.AiProject.Timetable.service;

import com.AiProject.Timetable.entity.Year;
import com.AiProject.Timetable.repository.YearRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class YearService {

    @Autowired
    private YearRepository yearRepo;

    public List<Year> getAllYears() {
        return yearRepo.findAll();
    }

    public List<Year> getYearsByDepartment(Long departmentId) {
        return yearRepo.findByDepartmentId(departmentId);
    }

    public Year getYearById(Long id) {
        return yearRepo.findById(id).orElse(null);
    }

    public Year saveYear(Year year) {
        return yearRepo.save(year);
    }

    public void deleteYear(Long id) {
        yearRepo.deleteById(id);
    }
}
*/

package com.AiProject.Timetable.service;

import com.AiProject.Timetable.entity.Year;
import com.AiProject.Timetable.repository.YearRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class YearService {
    private final YearRepository repo;

    public YearService(YearRepository repo) { this.repo = repo; }

    public List<Year> getAll() { return repo.findAll(); }
    public Year save(Year year) { return repo.save(year); }
    public void delete(Long id) { repo.deleteById(id); }
}

