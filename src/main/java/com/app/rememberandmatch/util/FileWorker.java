package com.app.rememberandmatch.util;

import com.app.rememberandmatch.exception.handler.GlobalExceptionHandler;
import com.app.rememberandmatch.model.Word;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.experimental.UtilityClass;

import java.io.File;
import java.io.IOException;
import java.util.List;

@UtilityClass
public class FileWorker {
    private final ObjectMapper mapper = new ObjectMapper();
    private final File dictionaryFile = new File("dictionary.json");

    public List<Word> readDictionary() {
        try {
            return mapper.readValue(dictionaryFile, mapper.getTypeFactory().constructCollectionType(List.class, Word.class));
        } catch (IOException e) {
            GlobalExceptionHandler.handleUnexpectedException(e);
            return List.of();
        }
    }

    public void writeDictionary(List<Word> dictionary){
        try  {
            mapper.writeValue(dictionaryFile, dictionary);
        } catch (IOException e) {
            GlobalExceptionHandler.handleUnexpectedException(e);
        }
    }
}
