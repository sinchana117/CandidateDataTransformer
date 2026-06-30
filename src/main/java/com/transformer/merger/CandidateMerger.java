package com.transformer.merger;

import com.transformer.model.*;
import com.transformer.normalizer.DataNormalizer;

import java.util.Comparator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CandidateMerger {

    private final DataNormalizer normalizer = new DataNormalizer();

    public CanonicalProfile merge(List<RawRecord> records) {

        CanonicalProfile profile = new CanonicalProfile();

        records.sort(Comparator.comparingInt(RawRecord::getSourcePriority));

        double totalPriority = 0;

        for (RawRecord record : records) {

            normalizer.normalize(record);

            totalPriority += record.getSourcePriority();

            // =========================
            // FULL NAME
            // =========================
            String name = (String) record.getRawFields().get("fullName");

            if (name != null && !name.isBlank()) {

                profile.setFullName(name);

                profile.getProvenance().put("full_name", record.getSourceName());
            }

            // =========================
            // EMAIL (CSV / GitHub)
            // =========================
            String email = (String) record.getRawFields().get("email");

            if (email != null && !profile.getEmails().contains(email)) {

                profile.getEmails().add(email);

                profile.getProvenance().put("emails", record.getSourceName());
            }

            // =========================
            // PHONE (CSV / GitHub)
            // =========================
            String phone = (String) record.getRawFields().get("phone");

            if (phone != null && !profile.getPhones().contains(phone)) {

                profile.getPhones().add(phone);

                profile.getProvenance().put("phones", record.getSourceName());
            }

            // =========================
            // HEADLINE
            // =========================
            String headline = (String) record.getRawFields().get("headline");

            if (headline != null) {

                profile.setHeadline(headline);

                profile.getProvenance().put("headline", record.getSourceName());
            }

            // =========================
            // RESUME EXTRACTION (NEW IMPORTANT PART)
            // =========================
            if (record.getRawFields().containsKey("resumeText")) {

                String resume = (String) record.getRawFields().get("resumeText");

                // EMAIL from resume (fallback)
                if (profile.getEmails().isEmpty()) {
                    Matcher m = Pattern.compile(
                            "[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+"
                    ).matcher(resume);

                    if (m.find()) {
                        profile.getEmails().add(m.group());
                        profile.getProvenance().put("emails", "resume_pdf");
                    }
                }

                // PHONE from resume (fallback)
                if (profile.getPhones().isEmpty()) {
                    Matcher m = Pattern.compile(
                            "\\+?[0-9]{10,13}"
                    ).matcher(resume);

                    if (m.find()) {
                        profile.getPhones().add(m.group());
                        profile.getProvenance().put("phones", "resume_pdf");
                    }
                }

                // SKILLS from resume (keyword-based extraction)
                String[] knownSkills = {
                        "Java", "Python", "Docker", "Git",
                        "Spring", "AWS", "SQL"
                };

                for (String skill : knownSkills) {

                    if (resume.toLowerCase().contains(skill.toLowerCase())) {

                        boolean exists = profile.getSkills()
                                .stream()
                                .anyMatch(s ->
                                        s.getName().equalsIgnoreCase(skill));

                        if (!exists) {

                            profile.getSkills().add(
                                    new Skill(skill, 4)
                            );
                        }
                    }
                }

                profile.getProvenance().put("resume", "resume_pdf");
            }

            // =========================
            // SKILLS (CSV + GitHub)
            // =========================
            if (record.getRawFields().containsKey("skills")) {

                List<String> skills =
                        (List<String>) record.getRawFields().get("skills");

                for (String skill : skills) {

                    boolean exists = profile.getSkills()
                            .stream()
                            .anyMatch(s ->
                                    s.getName().equalsIgnoreCase(skill));

                    if (!exists) {

                        profile.getSkills().add(
                                new Skill(skill, record.getSourcePriority())
                        );
                    }
                }

                profile.getProvenance().put("skills", record.getSourceName());
            }
        }

        // =========================
        // CONFIDENCE SCORE
        // =========================
        double confidenceScore = 0;

        int totalFields = 5; // name, email, phone, skills, resume

        int filledFields = 0;

        if (profile.getFullName() != null) filledFields++;
        if (!profile.getEmails().isEmpty()) filledFields++;
        if (!profile.getPhones().isEmpty()) filledFields++;
        if (!profile.getSkills().isEmpty()) filledFields++;
        if (profile.getHeadline() != null) filledFields++;

        confidenceScore = (filledFields / (double) totalFields) * 5.0;

        profile.setOverallConfidence(confidenceScore);

        return profile;
    }
}