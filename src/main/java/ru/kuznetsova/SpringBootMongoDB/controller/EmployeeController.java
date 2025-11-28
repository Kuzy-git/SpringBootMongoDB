package ru.kuznetsova.SpringBootMongoDB.controller;

import ru.kuznetsova.SpringBootMongoDB.model.Employee;
import ru.kuznetsova.SpringBootMongoDB.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable String id) {
        Optional<Employee> employee = employeeService.findById(id);
        return employee.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeService.save(employee);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable String id, @RequestBody Employee employee) {
        if (!employeeService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        employee.setId(id);
        return ResponseEntity.ok(employeeService.save(employee));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable String id) {
        if (!employeeService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        employeeService.deleteById(id);
        return ResponseEntity.ok().build();
    }

    // Специфические endpoints
    @GetMapping("/department/{department}")
    public List<Employee> getByDepartment(@PathVariable String department) {
        return employeeService.findByDepartment(department);
    }

    @GetMapping("/search")
    public List<Employee> searchEmployees(@RequestParam String name,
                                          @RequestParam Double minSalary,
                                          @RequestParam Double maxSalary) {
        return employeeService.searchEmployees(name, minSalary, maxSalary);
    }

    @GetMapping("/high-salary/{department}")
    public List<Employee> getHighPaidInDepartment(@PathVariable String department,
                                                  @RequestParam Double minSalary) {
        return employeeService.findHighPaidEmployeesInDepartment(department, minSalary);
    }

    @GetMapping("/without-email")
    public List<Employee> getEmployeesWithoutEmail() {
        return employeeService.findEmployeesWithoutEmail();
    }

    @PostMapping("/init-data")
    public String initializeData() {
        employeeService.createSampleData();
        return "Sample data created successfully!";
    }
}
