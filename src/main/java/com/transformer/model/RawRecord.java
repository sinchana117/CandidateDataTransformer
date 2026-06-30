package com.transformer.model;

import java.util.HashMap;
import java.util.Map;

public class RawRecord {

    private String sourceName;
    private int sourcePriority;
    private Map<String, Object> rawFields = new HashMap<>();

    public RawRecord() {
    }

    public String getSourceName() {
        return sourceName;
    }

    public void setSourceName(String sourceName) {
        this.sourceName = sourceName;
    }

    public int getSourcePriority() {
        return sourcePriority;
    }

    public void setSourcePriority(int sourcePriority) {
        this.sourcePriority = sourcePriority;
    }

    public Map<String, Object> getRawFields() {
        return rawFields;
    }

    public void setRawFields(Map<String, Object> rawFields) {
        this.rawFields = rawFields;
    }
}