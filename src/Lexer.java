public class Lexer {

    public static boolean analyze(String line) {

        if (line.contains("WRITEE")) {
            System.out.println("Lexical Error: Misspelled keyword.");
            return false;
        }

        // Add spaces around operators and symbols
        line = line.replaceAll("([=+\\-*/(),])", " $1 ");

        String[] tokens = line.trim().split("\\s+");

        System.out.print("Lexical Analysis: ");
        for (String token : tokens) {
            System.out.print("[" + token + "]");
        }
        System.out.println();

        return true;
    }
}