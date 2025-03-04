package com.app.rememberandmatch.service;

import com.app.rememberandmatch.model.Word;

import java.util.ArrayList;
import java.util.List;

public class DictionaryService {
    public final List<Word> dictionary = new ArrayList<>();

    public Boolean matchEngToRu(String eng, String ru){
        for (Word word: dictionary){
            if (word.getEng().equals(eng)){
                return word.getRu().equals(ru);
            }
        }
        return false;
    }
}
