package com.transformer.model;

public class Education {

    private String institution;
    private String degree;
    private String specialization;
    private String graduationYear;

    public Education() {
    }

    public Education(String institution, String degree,
                     String specialization, String graduationYear) {

        this.institution = institution;
        this.degree = degree;
        this.specialization = specialization;
        this.graduationYear = graduationYear;
    }

    public String getInstitution() {
        return institution;
    }

    public void setInstitution(String institution) {
        this.institution = institution;
    }

    public String getDegree() {
        return degree;
    }

    public void setDegree(String degree) {
        this.degree = degree;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getGraduationYear() {
        return graduationYear;
    }

    public void setGraduationYear(String graduationYear) {
        this.graduationYear = graduationYear;
    }
}
