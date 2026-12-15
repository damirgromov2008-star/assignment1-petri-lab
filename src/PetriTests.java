public class PetriTests {

    private static int passedCount = 0;
    private static int failedCount = 0;

    public static void main(String[] args) {
        runNormalCases();
        runBoundaryCases();
        runInvalidCases();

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

        Microbe splitter = new Microbe("Splitter", "Amoeba", 80, 2.0);
        Microbe child = splitter.divide();
        assertCase("Division splits energy evenly",
                child != null && splitter.getEnergy() == 40 && child.getEnergy() == 40);
        assertCase("Child gets next generation",
                child != null && child.getGeneration() == 2);

        PetriDish plate = new PetriDish("Culture A", 5);
        assertCase("Dish created", plate != null);

        boolean inserted = plate.add(alpha);
        assertCase("Microbe added to dish", inserted && plate.getCount() == 1);
        assertCase("Strongest finds highest energy", plate.strongest() == alpha);

        plate.add(new Microbe("M1", "Bacteria", 50, 1.0));
        plate.add(new Microbe("M2", "Amoeba", 50, 1.0));
        plate.add(new Microbe("M3", "Bacteria", 50, 1.0));
        plate.add(new Microbe("M4", "Amoeba", 50, 1.0));
        assertCase("Average energy is 54.0", plate.averageEnergy() == 54.0);

        assertCase("Valid index returns microbe", plate.get(0) == alpha);

        PetriDish simDish = new PetriDish("Sim Plate", 5);
        simDish.add(new Microbe("Starter", "Bacteria", 90, 1.0));
        int spawnedCount = simDish.tick();
        assertCase("Tick advances tick counter", simDish.getTickNumber() == 1);
        assertCase("Tick spawns daughter microbe", spawnedCount == 1 && simDish.getCount() == 2);

        PetriDish purgeDish = new PetriDish("Purge Plate", 3);
        purgeDish.add(new Microbe("Survivor", "Bacteria", 50, 1.0));
        purgeDish.add(new Microbe("Doomed", "Amoeba", 1, 2.0));
        purgeDish.get(1).live();
        int removedCount = purgeDish.removeDead();
        assertCase("removeDead clears dead microbes",
                removedCount == 1 && purgeDish.getCount() == 1 && purgeDish.get(0).getName().equals("Survivor"));
    }

    private static void runBoundaryCases() {
        Microbe edgeCap = new Microbe("Capper", "Bacteria", 70, 1.0);
        edgeCap.eat(30);
        assertCase("Energy hits 100 boundary", edgeCap.getEnergy() == 100);

        edgeCap.eat(15);
        assertCase("Energy stays capped at 100", edgeCap.getEnergy() == 100);

        Microbe zeroStart = new Microbe("ZeroStart", "Amoeba", 0, 1.0);
        assertCase("Zero initial energy stays alive before live()",
                zeroStart.isAlive() && zeroStart.getEnergy() == 0);

        zeroStart.live();
        assertCase("Zero energy microbe dies on live()", !zeroStart.isAlive());

        Microbe minSize = new Microbe("TinyOne", "Bacteria", 50, 0.5);
        assertCase("Min size 0.5 accepted", minSize.getSize() == 0.5);

        PetriDish maxCapDish = new PetriDish("MaxDish", 100);
        assertCase("Capacity 100 accepted", maxCapDish.getCapacity() == 100);

        PetriDish fullPlate = new PetriDish("FullPlate", 2);
        fullPlate.add(new Microbe("First", "Bacteria", 40, 1.0));
        fullPlate.add(new Microbe("Second", "Bacteria", 60, 1.0));
        boolean thirdAdded = fullPlate.add(new Microbe("Third", "Bacteria", 50, 1.0));
        assertCase("Full dish rejects extra microbe", !thirdAdded && fullPlate.getCount() == 2);
        assertCase("Negative index returns null", fullPlate.get(-1) == null);
    }

    private static void runInvalidCases() {
        Microbe badName = new Microbe("   ", "Bacteria", 50, 2.0);
        assertCase("Blank name defaults to microbe", badName.getName().equals("microbe"));

        assertCase("Blank setName returns false", !badName.setName(""));

        Microbe badSpecies = new Microbe("Valid", null, 50, 2.0);
        assertCase("Null species defaults to unknown", badSpecies.getSpecies().equals("unknown"));

        Microbe badEnergy = new Microbe("Valid", "Bacteria", 999, 2.0);
        assertCase("Out-of-range energy defaults to 50", badEnergy.getEnergy() == 50);

        Microbe badSize = new Microbe("Valid", "Bacteria", 50, -5.0);
        assertCase("Negative size defaults to 1.0", badSize.getSize() == 1.0);
        assertCase("NaN setSize is rejected", !badSize.setSize(Double.NaN) && badSize.getSize() == 1.0);

        Microbe corpse = new Microbe("Corpse", "Bacteria", 1, 2.0);
        corpse.live();
        assertCase("Dead microbe cannot eat", !corpse.eat(40));

        PetriDish badLabelDish = new PetriDish("", 5);
        assertCase("Blank label defaults to dish", badLabelDish.getLabel().equals("dish"));

        PetriDish badCapDish = new PetriDish("Dish", 0);
        assertCase("Capacity 0 defaults to 10", badCapDish.getCapacity() == 10);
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
