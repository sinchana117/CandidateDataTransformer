package com.transformer.output;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.transformer.model.CanonicalProfile;
import com.transformer.model.Skill;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ProjectionEngine {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static ObjectNode project(CanonicalProfile profile) throws Exception {

        JsonNode config = mapper.readTree(new File("config/config.json"));

        ObjectNode output = mapper.createObjectNode();

        JsonNode fields = config.get("fields");

        for (JsonNode field : fields) {

            String path = field.get("path").asText();
            String from = field.get("from").asText();

            switch (from) {

                case "fullName":
                    output.put(path, profile.getFullName());
                    break;

                case "emails[0]":
                    output.put(path,
                            profile.getEmails().isEmpty()
                                    ? ""
                                    : profile.getEmails().get(0));
                    break;

                case "phones[0]":
                    output.put(path,
                            profile.getPhones().isEmpty()
                                    ? ""
                                    : profile.getPhones().get(0));
                    break;

                case "skills":

                    List<String> skillNames = new ArrayList<>();

                    for (Skill skill : profile.getSkills()) {
                        skillNames.add(skill.getName());
                    }

                    output.putPOJO(path, skillNames);
                    break;
            }
        }

        if (config.get("include_confidence").asBoolean()) {

            output.put(
                    "overall_confidence",
                    profile.getOverallConfidence()
            );

            output.putPOJO(
                    "provenance_map",
                    profile.getProvenance()
            );
        }

        return output;
    }
}
