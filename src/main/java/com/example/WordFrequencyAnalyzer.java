package com.example;

import java.io.*;
import java.net.URL;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class WordFrequencyAnalyzer {
    public static void main(String[] args) {
        try {
            // Read the input file from resources
            URL resource = WordFrequencyAnalyzer.class.getClassLoader().getResource("input.txt");
            if (resource == null) {
                System.err.println("input.txt not found in resources directory.");
                return;
            }

            List<String> lines = Files.readAllLines(Paths.get(resource.toURI()));
            StringBuilder text = new StringBuilder();
            for (String line : lines) {
                text.append(line).append(" ");
            }

            // Normalize text: remove punctuation, convert to lowercase
            String cleanedText = text.toString().replaceAll("[^a-zA-Z0-9\\s]", "").toLowerCase();

            // Split into words
            String[] words = cleanedText.split("\\s+");

            // Count word frequencies
            Map<String, Integer> frequencyMap = new HashMap<>();
            for (String word : words) {
                if (!word.isEmpty()) {
                    frequencyMap.put(word, frequencyMap.getOrDefault(word, 0) + 1);
                }
            }

            // Sort by frequency (descending)
            List<Map.Entry<String, Integer>> sortedEntries = new ArrayList<>(frequencyMap.entrySet());
            sortedEntries.sort((a, b) -> b.getValue().compareTo(a.getValue()));

            // Prepare output directory
            Path outputDir = Paths.get("target/output");
            Files.createDirectories(outputDir);
            Path outputPath = outputDir.resolve("output.txt");

            // Write output
            try (BufferedWriter writer = Files.newBufferedWriter(outputPath)) {
                for (Map.Entry<String, Integer> entry : sortedEntries) {
                    writer.write(entry.getKey() + ": " + entry.getValue());
                    writer.newLine();
                }
            }

            System.out.println("Word frequency analysis completed.");
            System.out.println("Output written to: " + outputPath.toAbsolutePath());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
