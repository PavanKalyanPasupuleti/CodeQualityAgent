package com.quality.rules;

import java.util.List;

public interface Rule {

    String getRuleName();

    String check(List<String> fileLines);
}