package com.transformer.parser;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.transformer.model.RawRecord;

public class GitHubProfileParser implements SourceParser {

    private static final ObjectMapper mapper = new ObjectMapper();

    @Override
    public RawRecord parse(String filePath) throws Exception {

        JsonNode root = mapper.readTree(new java.io.File(filePath));

        RawRecord record = new RawRecord();

        record.setSourceName("github_profile");
        record.setSourcePriority(5);

        if (root.has("name"))
            record.getRawFields().put("fullName", root.get("name").asText());

        if (root.has("email"))
            record.getRawFields().put("email", root.get("email").asText());

        if (root.has("headline"))
            record.getRawFields().put("headline", root.get("headline").asText());

        if (root.has("skills"))
            record.getRawFields().put("skills",
                    mapper.convertValue(root.get("skills"), java.util.List.class));

        return record;
    }
}
