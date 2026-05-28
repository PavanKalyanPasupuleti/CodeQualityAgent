package com.quality.rules;

import java.util.List;

public class MethodLengthRule implements Rule {

    private static final int MAX_LINES = 50;

    @Override
    public String getRuleName() {
        return "Method Length Rule";
    }

    @Override
    public String check(List<String> lines) {

        if (lines.size() > MAX_LINES) {
            return "VIOLATION: File contains "
                    + lines.size()
                    + " lines (Limit: "
                    + MAX_LINES + ")";
        }

        return "PASS";
    }
}