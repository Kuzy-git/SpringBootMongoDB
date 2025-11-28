package ru.kuznetsova.SpringBootMongoDB.model;

public class Engineer extends Employee {
    private String specialization;
    private String licenseNumber;
    private Integer yearsOfExperience;

    public Engineer() {}

    public Engineer(String firstName, String lastName, String email, Double salary,
                    String department, String specialization, String licenseNumber, Integer yearsOfExperience) {
        super(firstName, lastName, email, salary, department);
        this.specialization = specialization;
        this.licenseNumber = licenseNumber;
        this.yearsOfExperience = yearsOfExperience;
    }

    // Геттеры и сеттеры
    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public String getLicenseNumber() { return licenseNumber; }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }

    public Integer getYearsOfExperience() { return yearsOfExperience; }
    public void setYearsOfExperience(Integer yearsOfExperience) { this.yearsOfExperience = yearsOfExperience; }
}