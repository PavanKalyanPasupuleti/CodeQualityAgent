package com.quality.rules;

import java.util.List;

public class EmptyLineRule implements Rule {

    @Override
    public String getRuleName() {
        return "Empty Line Rule";
    }

    @Override
    public String check(List<String> lines) {

        int emptyLines = 0;

        for (String line : lines) {
            if (line.trim().isEmpty()) {
                emptyLines++;
            }
        }

        if (emptyLines > 10) {
            return "WARNING: Too many empty lines (" + emptyLines + ")";
        }

        return "PASS";
    }
}