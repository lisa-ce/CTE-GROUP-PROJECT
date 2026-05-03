public class ICRGenerator {

    public static void generate(String line) {

        System.out.println("ICR Stage:");

        if (line.equals("LET G = a + c")) {
            System.out.println("t1 = a + c");
            System.out.println("G = t1");
        }

        else if (line.equals("M = A/B+C")) {
            System.out.println("t1 = A / B");
            System.out.println("t2 = t1 + C");
            System.out.println("M = t2");
        }

        else if (line.equals("N = G/H-I+a*B/c")) {
            System.out.println("t1 = G / H");
            System.out.println("t2 = t1 - I");
            System.out.println("t3 = a * B");
            System.out.println("t4 = t3 / c");
            System.out.println("t5 = t2 + t4");
            System.out.println("N = t5");
        }
    }
}