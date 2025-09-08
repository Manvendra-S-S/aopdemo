package com.aop.demo.service;
import java.util.HashMap;
import java.util.Map;

public class Test {
    public static void main(String[] args) {
        String text = "hello world hello Java hello ChatGPT world world";
        Map<String, Integer> frequencyMap = countWordFrequency(text);
        System.out.println(frequencyMap);
    }

    public static Map<String, Integer> countWordFrequency(String text) {
        Map<String, Integer> freqMap = new HashMap<>();
        String[] words = text.split(" "); // Split by whitespace

        for (String word : words) {
            word = word.replaceAll("[^a-zA-Z]", ""); // Remove punctuation, normalize
            if (!word.isEmpty()) {
                freqMap.put(word, freqMap.getOrDefault(word, 0) + 1);
            }
        }
        return freqMap;
    }
}


