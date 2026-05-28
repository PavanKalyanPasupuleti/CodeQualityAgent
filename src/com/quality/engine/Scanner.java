package com.quality.engine;
import com.quality.rules.Rule;
import java.util.ArrayList;
import java.util.List;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class Scanner {

    private final List<Rule> rules = new ArrayList<>();

    public void addRule(Rule rule) {
        rules.add(rule);
    }

    public void runAnalysis(String filePath) {

        try {

            List<String> lines =
                    Files.readAllLines(new File(filePath).toPath());

            System.out.println("\n=================================");
            System.out.println("Analyzing File: " + filePath);
            System.out.println("=================================");

            for (Rule rule : rules) {

                String result = rule.check(lines);

                System.out.println(
                        "[" + rule.getRuleName() + "] -> " + result
                );
            }

        } catch (IOException e) {

            System.out.println("ERROR: Cannot read file.");
            System.out.println(e.getMessage());
        }
    }
}