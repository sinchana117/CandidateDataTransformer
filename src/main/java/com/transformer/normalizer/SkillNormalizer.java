package com.transformer.normalizer;

import java.util.ArrayList;
import java.util.List;

public class SkillNormalizer {

    public static List<String> normalize(List<String> skills) {

        List<String> normalized = new ArrayList<>();

        if (skills == null) {
            return normalized;
        }

        for (String skill : skills) {

            skill = skill.trim();

            if (skill.equalsIgnoreCase("Java Core"))
                skill = "Java";

            if (skill.equalsIgnoreCase("J2EE"))
                skill = "Java";

            if (!normalized.contains(skill))
                normalized.add(skill);
        }

        return normalized;
    }
}
