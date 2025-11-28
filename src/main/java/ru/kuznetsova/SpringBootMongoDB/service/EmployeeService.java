package ru.kuznetsova.SpringBootMongoDB.service;

import ru.kuznetsova.SpringBootMongoDB.model.*;
import ru.kuznetsova.SpringBootMongoDB.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    // Базовые CRUD операции
    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }

    public Optional<Employee> findById(String id) {
        return employeeRepository.findById(id);
    }

    public Employee save(Employee employee) {
        return employeeRepository.save(employee);
    }

    public void deleteById(String id) {
        employeeRepository.deleteById(id);
    }

    // Специфические методы
    public List<Employee> findByDepartment(String department) {
        return employeeRepository.findByDepartment(department);
    }

    public List<Employee> findHighPaidEmployeesInDepartment(String department, Double minSalary) {
        return employeeRepository.findHighPaidEmployeesInDepartment(department, minSalary);
    }

    public List<Employee> searchEmployees(String namePattern, Double minSalary, Double maxSalary) {
        return employeeRepository.findByNameContainingAndSalaryBetween(namePattern, minSalary, maxSalary);
    }

    public List<Employee> findEmployeesWithoutEmail() {
        return employeeRepository.findEmployeesWithoutEmail();
    }

    public List<Employee> complexSearch(List<String> departments, Double minSalary, String namePattern) {
        return employeeRepository.findComplexSearch(departments, minSalary, namePattern);
    }

    // Создание тестовых данных
    public void createSampleData() {
        // Инженеры
        Engineer engineer1 = new Engineer("Иван", "Петров", "ivan@company.com", 75000.0,
                "Engineering", "Electrical", "EL12345", 5);
        Engineer engineer2 = new Engineer("Мария", "Сидорова", "maria@company.com", 82000.0,
                "Engineering", "Mechanical", "ME67890", 7);

        // Техники
        Technician tech1 = new Technician("Алексей", "Кузнецов", "alexey@company.com", 45000.0,
                "Production", "Workshop A", "Senior", true);
        Technician tech2 = new Technician("Ольга", "Васильева", null, 42000.0,
                "Production", "Workshop B", "Junior", false);

        // Дизайнеры
        Designer designer1 = new Designer("Дмитрий", "Орлов", "dmitry@company.com", 68000.0,
                "Design", List.of("AutoCAD", "SolidWorks", "Fusion360"),
                "Industrial Design", 12);
        Designer designer2 = new Designer("Екатерина", "Николаева", "ekaterina@company.com", 72000.0,
                "Design", List.of("Photoshop", "Illustrator", "InDesign"),
                "Graphic Design", 8);

        employeeRepository.saveAll(List.of(engineer1, engineer2, tech1, tech2, designer1, designer2));
    }
}
