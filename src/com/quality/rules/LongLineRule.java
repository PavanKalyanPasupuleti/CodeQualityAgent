package com.quality.rules;

import java.util.List;

public class LongLineRule implements Rule {

    private static final int MAX_LENGTH = 100;

    @Override
    public String getRuleName() {
        return "Long Line Rule";
    }

    @Override
    public String check(List<String> lines) {

        int lineNumber = 1;

        for (String line : lines) {

            if (line.length() > MAX_LENGTH) {

                return "VIOLATION: Line "
                        + lineNumber
                        + " exceeds "
                        + MAX_LENGTH
                        + " characters.";
            }

            lineNumber++;
        }

        return "PASS";
    }
}