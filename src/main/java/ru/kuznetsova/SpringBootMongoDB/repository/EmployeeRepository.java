package ru.kuznetsova.SpringBootMongoDB.repository;

import ru.kuznetsova.SpringBootMongoDB.model.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends MongoRepository<Employee, String> {

    // Базовые методы (предоставляются Spring Data MongoDB)
    List<Employee> findByDepartment(String department);
    Optional<Employee> findByEmail(String email);
    List<Employee> findBySalaryGreaterThan(Double salary);

    // Сложный запрос 1: Поиск сотрудников с высокой зарплатой в определенном отделе с сортировкой
    @Query("{ 'department': ?0, 'salary': { $gte: ?1 } }")
    List<Employee> findHighPaidEmployeesInDepartment(String department, Double minSalary);

    // Сложный запрос 2: Поиск по частичному совпадению имени/фамилии и диапазону зарплаты
    @Query("{ " +
            "  $and: [ " +
            "    { $or: [ " +
            "        { 'firstName': { $regex: ?0, $options: 'i' } }, " +
            "        { 'lastName': { $regex: ?0, $options: 'i' } } " +
            "    ] }, " +
            "    { 'salary': { $gte: ?1, $lte: ?2 } } " +
            "  ] " +
            "}")
    List<Employee> findByNameContainingAndSalaryBetween(String namePattern, Double minSalary, Double maxSalary);

    // Сложный запрос 3: Агрегация - средняя зарплата по отделам
    @Query(value = "{}", sort = "{ 'department': 1, 'salary': -1 }")
    List<Employee> findAllSortedByDepartmentAndSalary();

    // Сложный запрос 4: Поиск сотрудников без email (отсутствие поля)
    @Query("{ 'email': { $exists: false } }")
    List<Employee> findEmployeesWithoutEmail();

    // Сложный запрос 5: Комплексный поиск с несколькими условиями
    @Query("{ " +
            "  $and: [ " +
            "    { 'department': { $in: ?0 } }, " +
            "    { 'salary': { $gt: ?1 } }, " +
            "    { $or: [ " +
            "        { 'firstName': { $regex: ?2, $options: 'i' } }, " +
            "        { 'lastName': { $regex: ?2, $options: 'i' } } " +
            "    ] } " +
            "  ] " +
            "}")
    List<Employee> findComplexSearch(List<String> departments, Double minSalary, String namePattern);
}
