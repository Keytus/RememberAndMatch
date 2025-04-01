package com.app.rememberandmatch.util;

import lombok.experimental.UtilityClass;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;

//https://coderanch.com/t/716314/java/Handshake-error-web-connections
@UtilityClass
public class Translator {

    private String GOOGLE_SCRIPT_URL = "https://script.google.com/macros/s/AKfycbw_2m83QFhfG_yMaRfvbh3kYfG05Edo94ZMD1CQAWiYiPUJ4NaJ-8y1CIabn7BVgrie/exec";

    public String translate(String langFrom, String langTo, String text) throws IOException, NoSuchAlgorithmException, KeyManagementException {
        String urlStr = GOOGLE_SCRIPT_URL +
                "?q=" + URLEncoder.encode(text, "UTF-8") +
                "&target=" + langTo +
                "&source=" + langFrom;
        URL url = new URL(urlStr);
        StringBuilder response = new StringBuilder();
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestProperty("User-Agent", "Mozilla/5.0");
        BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
        String inputLine;
        while ((inputLine = in.readLine()) != null) {
            response.append(inputLine);
        }
        in.close();
        return response.toString();
    }
}
