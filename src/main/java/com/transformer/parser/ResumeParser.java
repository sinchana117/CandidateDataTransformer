package com.transformer.parser;

import com.transformer.model.RawRecord;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.File;
import java.io.IOException;

public class ResumeParser implements SourceParser {

    @Override
    public RawRecord parse(String filePath) {

        RawRecord record = new RawRecord();

        record.setSourceName("resume");
        record.setSourcePriority(4);

        try {

            PDDocument document = Loader.loadPDF(new File(filePath));

            PDFTextStripper stripper = new PDFTextStripper();

            String resumeText = stripper.getText(document);

            document.close();

            record.getRawFields().put("resumeText", resumeText);

            System.out.println("Resume PDF parsed successfully.");

        } catch (IOException e) {

            System.out.println("Error reading resume PDF.");

            e.printStackTrace();
        }

        return record;
    }
}