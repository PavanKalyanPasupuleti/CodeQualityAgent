import com.quality.engine.Scanner;

import com.quality.rules.MethodLengthRule;
import com.quality.rules.EmptyLineRule;
import com.quality.rules.LongLineRule;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner();

        scanner.addRule(new MethodLengthRule());
        scanner.addRule(new EmptyLineRule());
        scanner.addRule(new LongLineRule());

        scanner.runAnalysis("src/Main.java"); 
    }
}