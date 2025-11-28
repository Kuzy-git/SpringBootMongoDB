package ru.kuznetsova.SpringBootMongoDB.model;

import java.util.List;

public class Designer extends Employee {
    private List<String> softwareSkills;
    private String designSpecialization;
    private Integer projectsCompleted;

    public Designer() {}

    public Designer(String firstName, String lastName, String email, Double salary,
                    String department, List<String> softwareSkills, String designSpecialization, Integer projectsCompleted) {
        super(firstName, lastName, email, salary, department);
        this.softwareSkills = softwareSkills;
        this.designSpecialization = designSpecialization;
        this.projectsCompleted = projectsCompleted;
    }

    // Геттеры и сеттеры
    public List<String> getSoftwareSkills() { return softwareSkills; }
    public void setSoftwareSkills(List<String> softwareSkills) { this.softwareSkills = softwareSkills; }

    public String getDesignSpecialization() { return designSpecialization; }
    public void setDesignSpecialization(String designSpecialization) { this.designSpecialization = designSpecialization; }

    public Integer getProjectsCompleted() { return projectsCompleted; }
    public void setProjectsCompleted(Integer projectsCompleted) { this.projectsCompleted = projectsCompleted; }
}
