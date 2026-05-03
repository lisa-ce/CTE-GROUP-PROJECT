public class Main {

    public static void main(String[] args) {

        String[] program = {
                "BEGIN",
                "INTEGER A, B, C, E, M, N, G, H, I, a, c",
                "INPUT A, B, C",
                "LET B = A */ M",
                "LET G = a + c",
                "temp = <s%**h - j / w +d +*$&;",
                "M = A/B+C",
                "N = G/H-I+a*B/c",
                "WRITE M",
                "WRITEE F;",
                "END"
        };

        // LINE-BY-LINE PROCESSING
        for (String line : program) {

            System.out.println("\n==============================");
            System.out.println("Processing Line: " + line);

            if (!Lexer.analyze(line)) continue;
            if (!SemanticAnalyzer.check(line)) continue;
            if (!Parser.parse(line)) continue;

            if (line.equals("LET G = a + c") ||
                    line.equals("M = A/B+C") ||
                    line.equals("N = G/H-I+a*B/c")) {

                ICRGenerator.generate(line);
                CodeGenerator.generate(line);
                Optimizer.optimize(line);
                TargetMachine.convert(line);
            } else {
                System.out.println("✔ Line is valid (No further compilation required)");
            }
        }

        //  FULL PROGRAM PROCESSING (SECOND REQUIREMENT)
        System.out.println("\n==============================");
        System.out.println("FULL PROGRAM ANALYSIS");

        String fullProgram = String.join(" ", program);

        if (Lexer.analyze(fullProgram) &&
                SemanticAnalyzer.check(fullProgram) &&
                Parser.parse(fullProgram)) {

            System.out.println("✔ Full program processed successfully.");
        }
    }
}