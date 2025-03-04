package com.app.rememberandmatch.util;

import com.app.rememberandmatch.model.Word;
import lombok.experimental.UtilityClass;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@UtilityClass
public class FileWorker {
    private final ObjectMapper mapper = new ObjectMapper();
    private final File dictionaryFile = new File("dictionary.json");

    public List<Word> readDictionary() {
        try {
            return mapper.readValue(dictionaryFile, mapper.getTypeFactory().constructCollectionType(List.class, Word.class));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void writeDictionary(List<Word> dictionary){
        try  {
            mapper.writeValue(dictionaryFile, dictionary);
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }
}
