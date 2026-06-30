package com.transformer.model;

import java.util.*;

public class CanonicalProfile {

    private String candidateId;
    private String fullName;

    private List<String> emails;
    private List<String> phones;

    private Location location;

    private Map<String, String> links;

    private String headline;

    private Double yearsOfExperience;

    private List<Skill> skills;

    private List<Experience> experience;

    private List<Education> education;

    private Map<String, String> provenance;

    private double overallConfidence;

    public CanonicalProfile() {
        this.candidateId = UUID.randomUUID().toString();
        this.emails = new ArrayList<>();
        this.phones = new ArrayList<>();
        this.links = new HashMap<>();
        this.skills = new ArrayList<>();
        this.experience = new ArrayList<>();
        this.education = new ArrayList<>();
        this.provenance = new HashMap<>();
    }

    public String getCandidateId() {
        return candidateId;
    }

    public String getFullName() {
        return fullName;
    }

    public List<String> getEmails() {
        return emails;
    }

    public List<String> getPhones() {
        return phones;
    }

    public Location getLocation() {
        return location;
    }

    public Map<String, String> getLinks() {
        return links;
    }

    public String getHeadline() {
        return headline;
    }

    public Double getYearsOfExperience() {
        return yearsOfExperience;
    }

    public List<Skill> getSkills() {
        return skills;
    }

    public List<Experience> getExperience() {
        return experience;
    }

    public List<Education> getEducation() {
        return education;
    }

    public Map<String, String> getProvenance() {
        return provenance;
    }

    public double getOverallConfidence() {
        return overallConfidence;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public void setHeadline(String headline) {
        this.headline = headline;
    }

    public void setYearsOfExperience(Double yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    public void setOverallConfidence(double overallConfidence) {
        this.overallConfidence = overallConfidence;
    }
}
