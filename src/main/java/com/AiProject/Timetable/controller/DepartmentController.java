/* package com.AiProject.Timetable.controller;

import com.AiProject.Timetable.entity.Department;
import com.AiProject.Timetable.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/departments")

public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @GetMapping
    public List<Department> getAllDepartments() {
        return departmentService.getAllDepartments();
    }

    @GetMapping("/{id}")
    public Department getDepartmentById(@PathVariable Long id) {
        return departmentService.getDepartmentById(id);
    }

    @PostMapping
    public Department createDepartment(@RequestBody Department department) {
        return departmentService.saveDepartment(department);
    }

    @PutMapping("/{id}")
    public Department updateDepartment(@PathVariable Long id, @RequestBody Department department) {
        Department existing = departmentService.getDepartmentById(id);
        if(existing != null){
            existing.setName(department.getName());
            return departmentService.saveDepartment(existing);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
        return "Department deleted successfully";
    }
}

*/
/* 
package com.AiProject.Timetable.controller;

import com.AiProject.Timetable.entity.Department;
import com.AiProject.Timetable.service.DepartmentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/departments")

public class DepartmentController {

    private final DepartmentService service;
    public DepartmentController(DepartmentService service) { this.service = service; }

    @GetMapping
    public List<Department> getAll() { return service.getAll(); }

    @PostMapping
    public Department create(@RequestBody Department department) { return service.save(department); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
*/
package com.AiProject.Timetable.controller;

import com.AiProject.Timetable.entity.Department;
import com.AiProject.Timetable.service.DepartmentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/departments")
 // or your frontend port
public class DepartmentController {

    private final DepartmentService service;

    public DepartmentController(DepartmentService service) { this.service = service; }

    @GetMapping
    public List<Department> getAll() { return service.getAll(); }

    @PostMapping
    public Department add(@RequestBody Department department) { return service.save(department); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
