package com.transformer.parser;

import com.opencsv.CSVReader;
import com.transformer.model.RawRecord;

import java.io.FileReader;

public class RecruiterCsvParser implements SourceParser {

    @Override
    public RawRecord parse(String filePath) throws Exception {

        CSVReader reader = new CSVReader(new FileReader(filePath));

        reader.readNext(); // Skip header

        String[] row = reader.readNext();

        RawRecord record = new RawRecord();

        record.setSourceName("recruiter_csv");
        record.setSourcePriority(3);

        record.getRawFields().put("fullName", row[0]);
        record.getRawFields().put("email", row[1]);
        record.getRawFields().put("phone", row[2]);
        record.getRawFields().put("currentCompany", row[3]);

        reader.close();

        return record;
    }
}
