/*package com.AiProject.Timetable.service;

import com.AiProject.Timetable.entity.Department;
import com.AiProject.Timetable.repository.DepartmentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DepartmentService {
    private final DepartmentRepository repo;

    public DepartmentService(DepartmentRepository repo) { this.repo = repo; }

    public List<Department> getAll() { return repo.findAll(); }
    public Department save(Department department) { return repo.save(department); }
    public void delete(Long id) { repo.deleteById(id); }
} */

package com.AiProject.Timetable.service;

import com.AiProject.Timetable.entity.Department;
import com.AiProject.Timetable.repository.DepartmentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DepartmentService {
    private final DepartmentRepository repo;

    public DepartmentService(DepartmentRepository repo) { this.repo = repo; }

    public List<Department> getAll() { return repo.findAll(); }
    public Department save(Department department) { return repo.save(department); }
    public void delete(Long id) { repo.deleteById(id); }
}
