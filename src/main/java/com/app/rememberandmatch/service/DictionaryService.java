package com.app.rememberandmatch.service;

import com.app.rememberandmatch.model.Word;

import java.util.ArrayList;
import java.util.List;

public class DictionaryService {
    public final List<Word> dictionary = new ArrayList<>();

    public Boolean addWord(Word word){
        for (Word wordInDictionary: dictionary){
            if (word.equals(wordInDictionary)){
                return false;
            }
        }
        dictionary.add(word);
        return true;
    }

    public Boolean matchEngToRu(String eng, String ru){
        for (Word word: dictionary){
            if (word.getEng().equals(eng)){
                return word.getRu().equals(ru);
            }
        }
        return false;
    }
}
