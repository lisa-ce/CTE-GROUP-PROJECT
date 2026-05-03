public class SemanticAnalyzer {

    public static boolean check(String line) {

        // Invalid symbols → Semantic error (as per assignment)
        if (line.matches(".*[%$&<>].*")) {
            System.out.println("Semantic Error: Invalid symbol found.");
            return false;
        }

        if (line.startsWith("temp")) {
            System.out.println("Semantic Error: Undeclared variable.");
            return false;
        }

        System.out.println("Semantic Analysis: ✔ Meaning is valid.");
        return true;
    }
}