package com.example.systemoptimizer.utils;

import com.example.systemoptimizer.model.CommandData;
import com.google.gson.Gson;

public class JsonUtils {
    private static final Gson gson = new Gson();

    public static CommandData parseCommand(String jsonString) {
        try {
            return gson.fromJson(jsonString, CommandData.class);
        } catch (Exception e) {
            return null;
        }
    }

    public static String toJson(Object object) {
        return gson.toJson(object);
    }
}