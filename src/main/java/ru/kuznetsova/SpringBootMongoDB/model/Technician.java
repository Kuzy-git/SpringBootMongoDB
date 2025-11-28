package ru.kuznetsova.SpringBootMongoDB.model;

public class Technician extends Employee {
    private String workshop;
    private String qualification;
    private Boolean nightShift;

    public Technician() {}

    public Technician(String firstName, String lastName, String email, Double salary,
                      String department, String workshop, String qualification, Boolean nightShift) {
        super(firstName, lastName, email, salary, department);
        this.workshop = workshop;
        this.qualification = qualification;
        this.nightShift = nightShift;
    }

    // Геттеры и сеттеры
    public String getWorkshop() { return workshop; }
    public void setWorkshop(String workshop) { this.workshop = workshop; }

    public String getQualification() { return qualification; }
    public void setQualification(String qualification) { this.qualification = qualification; }

    public Boolean getNightShift() { return nightShift; }
    public void setNightShift(Boolean nightShift) { this.nightShift = nightShift; }
}