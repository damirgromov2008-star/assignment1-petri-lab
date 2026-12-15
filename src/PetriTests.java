public class PetriTests {

    private static int passedCount = 0;
    private static int failedCount = 0;

    public static void main(String[] args) {
        runNormalCases();

        int totalRuns = passedCount + failedCount;
        System.out.println("\n--- Summary ---");
        System.out.println("Passed: " + passedCount);
        System.out.println("Failed: " + failedCount);
        System.out.println("Total checks: " + totalRuns);
    }

    private static void runNormalCases() {
        Microbe alpha = new Microbe("Alpha", "Bacteria", 50, 2.0);
        assertCase("Microbe initialized", alpha != null);

        boolean fedOk = alpha.eat(20);
        assertCase("Eating adds energy", fedOk && alpha.getEnergy() == 70);

        assertCase("Metabolism matches size 2.0", alpha.metabolism() == 6);
    }

    private static void assertCase(String label, boolean passed) {
        if (passed) {
            passedCount++;
            System.out.println("PASS: " + label);
        } else {
            failedCount++;
            System.out.println("FAIL: " + label);
        }
    }
}