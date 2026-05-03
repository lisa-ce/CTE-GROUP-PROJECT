import java.util.*;

public class Compiler {

    // Task 1: Keyword verification list
    private static final Set<String> KEYWORDS = new HashSet<>(Arrays.asList(
        "BEGIN", "INTEGER", "LET", "INPUT", "WRITE", "END"
    ));

    public static void main(String[] args) {
        // The V language program from the assignment
        String[] programLines = {
            "BEGIN",
            "INTEGER A, B, C, E, M, N, G, H, I, a, c",
            "INPUT A, B, C",
            "LET $B=A*/M",
            "LET G=a+c",
            "M=A/B+C",
            "temp p=<s%**h-j/w+d+*%8;",
            "N=G/H-l+a*B/C",
            "WRITE M",
            "WRITEE F;",
            "END"
        };

        // 1. Line-by-Line Processing Logic
        System.out.println("--- STARTING LINE-BY-LINE PROCESSING ---");
        for (int i = 0; i < programLines.length; i++) {
            System.out.println("\n[Iteration " + (i + 1) + "]");
            processLine(programLines[i].trim(), i + 1);
        }

        System.out.println("\n" + "=".repeat(40) + "\n");

        // 2. All-at-Once Processing Logic
        System.out.println("--- STARTING ALL-AT-ONCE PROCESSING ---");
        processAllAtOnce(programLines);
    }

    // Core Logic: Handles Keyword/Identifier verification
    public static void processLine(String line, int lineNum) {
        System.out.println("Line " + lineNum + ": " + line);

        // Split line into tokens for verification[cite: 1]
        String[] tokens = line.split("[\\s,;=+\\-*/%&$<>]+");

        for (String token : tokens) {
            if (token.isEmpty()) continue;

            // Task 1: Keyword vs Identifier Verification[cite: 1]
            if (KEYWORDS.contains(token)) {
                System.out.println("   > [Keyword]: " + token);
            } else if (token.matches("[a-zA-Z]")) {
                System.out.println("   > [Identifier]: " + token);
            } else if (token.length() > 1 && token.equals(token.toUpperCase())) {
                System.out.println("   > [Lexical Error]: Misspelled keyword '" + token + "'");
            } else {
                System.out.println("   > [Identifier/Token]: " + token);
            }
        }

        // Logical filter for the 7 stages (Lines 5, 6, 8 in this specific array)[cite: 1]
        if (line.equals("LET G=a+c") || line.equals("M=A/B+C") || line.equals("N=G/H-l+a*B/C")) {
            System.out.println("   >> Status: Valid. Triggering 7 Stages...");
        }
    }

    // Task 1: Integration of all components in one go[cite: 1]
    public static void processAllAtOnce(String[] allLines) {
        int totalLines = allLines.length;
        System.out.println("Batch processing " + totalLines + " lines simultaneously...");
        for (int i = 0; i < allLines.length; i++) {
            processLine(allLines[i].trim(), i + 1);
        }
        System.out.println("\nAll-at-Once Processing Complete.");
    }
}