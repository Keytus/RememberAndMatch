package com.app.rememberandmatch.util;

import lombok.experimental.UtilityClass;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@UtilityClass
public class FileWorker {
    private final ObjectMapper mapper = new ObjectMapper();
    private final File dictionaryFile = new File("dictionary.json");

    public Map<String, String> readDictionary() {
        try {
            return mapper.readValue(dictionaryFile, HashMap.class);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void writeDictionary(Map<String, String> dictionary){
        try  {
            mapper.writeValue(dictionaryFile, dictionary);
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }
}
