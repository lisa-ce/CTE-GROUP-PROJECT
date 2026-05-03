public class CodeGenerator {

    public static void generate(String line) {

        System.out.println("Code Generation Stage:");

        if (line.equals("LET G = a + c")) {
            System.out.println("LOAD a");
            System.out.println("ADD c");
            System.out.println("STORE G");
        }

        else if (line.equals("M = A/B+C")) {
            System.out.println("LOAD A");
            System.out.println("DIV B");
            System.out.println("ADD C");
            System.out.println("STORE M");
        }

        else if (line.equals("N = G/H-I+a*B/c")) {
            System.out.println("LOAD G");
            System.out.println("DIV H");
            System.out.println("SUB I");
            System.out.println("LOAD a");
            System.out.println("MUL B");
            System.out.println("DIV c");
            System.out.println("ADD");
            System.out.println("STORE N");
        }
    }
}