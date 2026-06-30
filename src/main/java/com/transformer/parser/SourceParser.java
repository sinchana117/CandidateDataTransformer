package com.transformer.parser;

import com.transformer.model.RawRecord;

public interface SourceParser {

    RawRecord parse(String filePath) throws Exception;

}