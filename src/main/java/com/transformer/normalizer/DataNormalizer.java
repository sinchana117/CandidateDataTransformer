package com.transformer.normalizer;

import com.transformer.model.RawRecord;

import java.util.List;

public class DataNormalizer {

    public void normalize(RawRecord record) {

        if (record.getRawFields().containsKey("phone")) {

            String phone = (String) record.getRawFields().get("phone");

            record.getRawFields().put(
                    "phone",
                    PhoneNormalizer.normalize(phone)
            );
        }

        if (record.getRawFields().containsKey("skills")) {

            List<String> skills =
                    (List<String>) record.getRawFields().get("skills");

            record.getRawFields().put(
                    "skills",
                    SkillNormalizer.normalize(skills)
            );
        }
    }
}
