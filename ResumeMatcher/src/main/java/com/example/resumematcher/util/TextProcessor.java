package com.example.resumematcher.util;

import java.util.*;


public class TextProcessor {

    private static final Set<String> STOPWORDS = Set.of(
            "a","an","the","is","are","in","on","at","to","for","with","and","or","of"
    );

    public static List<String> tokenize(String text) {
        text = text.toLowerCase().replaceAll("[^a-z0-9 ]", " ");
        String[] words = text.split("\\s+");

        List<String> tokens = new ArrayList<>();
        for (String word : words) {
            if (!STOPWORDS.contains(word) && word.length() > 2) {
                tokens.add(word);
            }
        }
        return tokens;
    }

    public static Map<String, Integer> termFrequency(List<String> tokens) {
        Map<String, Integer> tf = new HashMap<>();
        for (String word : tokens) {
            tf.put(word, tf.getOrDefault(word, 0) + 1);
        }
        return tf;
    }
}