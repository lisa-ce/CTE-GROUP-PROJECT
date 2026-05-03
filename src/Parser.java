public class Parser {

    public static boolean parse(String line) {

        if (line.contains("*/") || line.contains("+*") ||
                line.contains("-/") || line.contains("*+") ||
                line.contains("/+")) {

            System.out.println("Syntax Error: Invalid operator combination.");
            return false;
        }

        if (line.contains(";")) {
            System.out.println("Syntax Error: Semicolon not allowed.");
            return false;
        }

        if (line.matches(".*\\d.*")) {
            System.out.println("Syntax Error: Numbers not allowed.");
            return false;
        }

        System.out.println("Syntax Analysis: ✔ Valid structure.");
        return true;
    }
}