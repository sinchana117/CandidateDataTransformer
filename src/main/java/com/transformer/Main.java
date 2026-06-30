package com.transformer;

import com.fasterxml.jackson.databind.node.ObjectNode;
import com.transformer.merger.CandidateMerger;
import com.transformer.model.CanonicalProfile;
import com.transformer.model.RawRecord;
import com.transformer.output.JsonFileWriter;
import com.transformer.output.ProjectionEngine;
import com.transformer.parser.GitHubProfileParser;
import com.transformer.parser.RecruiterCsvParser;
import com.transformer.parser.ResumeParser;
import com.transformer.parser.SourceParser;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        try {

            System.out.println("==============================================");
            System.out.println(" Candidate Data Transformer");
            System.out.println("==============================================");

            // ==============================
            // Initialize Parsers
            // ==============================
            SourceParser csvParser = new RecruiterCsvParser();
            SourceParser githubParser = new GitHubProfileParser();
            SourceParser resumeParser = new ResumeParser();

            // ==============================
            // Parse Input Files
            // ==============================
            RawRecord recruiterRecord =
                    csvParser.parse("input/recruiter.csv");

            RawRecord githubRecord =
                    githubParser.parse("input/github.json");

            RawRecord resumeRecord =
                    resumeParser.parse("input/resume.pdf");

            // ==============================
            // Merge All Sources
            // ==============================
            List<RawRecord> records = Arrays.asList(
                    recruiterRecord,
                    githubRecord,
                    resumeRecord
            );

            CandidateMerger merger = new CandidateMerger();

            CanonicalProfile profile = merger.merge(records);

            // ==============================
            // Dynamic Projection
            // ==============================
            ObjectNode output =
                    ProjectionEngine.project(profile);

            // ==============================
            // Write Output JSON File
            // ==============================
            JsonFileWriter.write(output);

            // ==============================
            // Print Output
            // ==============================
            System.out.println(output.toPrettyString());

            System.out.println();
            System.out.println("==============================================");
            System.out.println(" Pipeline executed successfully.");
            System.out.println(" Output saved to output/candidate-profile.json");
            System.out.println("==============================================");

        } catch (Exception e) {

            System.out.println("Pipeline execution failed!");
            e.printStackTrace();

        }

    }
}
