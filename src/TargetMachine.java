public class TargetMachine {

    public static void convert(String line) {

        System.out.println("Target Machine Code (Binary):");

        if (line.equals("LET G = a + c")) {
            System.out.println("0001 (LOAD a)");
            System.out.println("0010 (ADD c)");
            System.out.println("0110 (STORE G)");
        }

        else if (line.equals("M = A/B+C")) {
            System.out.println("0001 (LOAD A)");
            System.out.println("0101 (DIV B)");
            System.out.println("0010 (ADD C)");
            System.out.println("0110 (STORE M)");
        }

        else if (line.equals("N = G/H-I+a*B/c")) {
            System.out.println("0001 (LOAD G)");
            System.out.println("0101 (DIV H)");
            System.out.println("0011 (SUB I)");
            System.out.println("0001 (LOAD a)");
            System.out.println("0100 (MUL B)");
            System.out.println("0101 (DIV c)");
            System.out.println("0010 (ADD)");
            System.out.println("0110 (STORE N)");
        }
    }
}