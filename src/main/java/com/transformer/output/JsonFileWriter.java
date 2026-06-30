package com.transformer.output;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.File;

public class JsonFileWriter {

    private static final ObjectMapper mapper =
            new ObjectMapper();

    public static void write(ObjectNode json)
            throws Exception {

        File outputDir = new File("output");

        if (!outputDir.exists()) {
            outputDir.mkdirs();
        }

        mapper.writerWithDefaultPrettyPrinter()
                .writeValue(
                        new File(outputDir,
                                "candidate-profile.json"),
                        json
                );
    }
}