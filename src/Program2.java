public class Program2 {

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

        System.out.println("\n==============================");
        System.out.println("PROGRAM 2: FULL PROGRAM ANALYSIS ALL AT ONCE");
        System.out.println("==============================");

        String fullProgram = String.join("\n", program);

        System.out.println(fullProgram);

        System.out.println("\nChecking full program at once...\n");

        boolean hasErrors = false;

        if (!Lexer.analyze(fullProgram)) {
            hasErrors = true;
        }

        if (!Parser.parse(fullProgram)) {
            hasErrors = true;
        }

        if (!SemanticAnalyzer.check(fullProgram)) {
            hasErrors = true;
        }

        System.out.println("\n==============================");
        System.out.println("VALID LINES GOING THROUGH 7 STAGES");
        System.out.println("==============================");

        for (String line : program) {
            if (line.equals("LET G = a + c") ||
                    line.equals("M = A/B+C") ||
                    line.equals("N = G/H-I+a*B/c")) {

                System.out.println("\nProcessing valid line: " + line);
                ICRGenerator.generate(line);
                CodeGenerator.generate(line);
                Optimizer.optimize(line);
                TargetMachine.convert(line);
            }
        }

        System.out.println("\n==============================");
        if (hasErrors) {
            System.out.println("Full program contains errors, but valid lines were translated successfully.");
        } else {
            System.out.println("Full program processed successfully.");
        }
    }
}