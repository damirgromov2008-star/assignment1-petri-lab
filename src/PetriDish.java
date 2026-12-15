public class PetriDish {
    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;

    public PetriDish(String label, int capacity) {
        boolean invalidLabel = (label == null || label.isBlank());
        this.label = invalidLabel ? "dish" : label;

        int validCapacity = (capacity >= 1 && capacity <= 100) ? capacity : 10;
        this.slots = new Microbe[validCapacity];
        this.count = 0;
        this.tickNumber = 0;
    }

    public String getLabel() {
        return label;
    }

    public int getCount() {
        return count;
    }

    public int getTickNumber() {
        return tickNumber;
    }

    public int getCapacity() {
        return slots.length;
    }

    public boolean add(Microbe m) {
        if (m == null) {
            return false;
        }
        if (count == slots.length) {
            return false;
        }

        slots[count++] = m;
        return true;
    }

    public Microbe get(int index) {
        boolean outOfBounds = (index < 0) || (index >= count);
        return outOfBounds ? null : slots[index];
    }

    public void feedAll(int portion) {
        int idx = 0;
        while (idx < count) {
            Microbe current = slots[idx];
            current.eat(portion);
            idx++;
        }
    }

    public int tick() {
        tickNumber += 1;
        int initialCount = count;

        for (int idx = 0; idx < initialCount; idx++) {
            slots[idx].live();
        }

        int bornCount = 0;
        for (int idx = 0; idx < initialCount; idx++) {
            Microbe offspring = slots[idx].divide();
            boolean added = (offspring != null) && add(offspring);
            if (added) {
                bornCount++;
            }
        }

        return bornCount;
    }

    public int countAlive() {
        int alive = 0;
        for (Microbe m : slots) {
            if (m == null) {
                break;
            }
            if (m.isAlive()) {
                alive++;
            }
        }
        return alive;
    }

    public Microbe strongest() {
        Microbe best = null;
        int maxEnergy = Integer.MIN_VALUE;

        for (int idx = 0; idx < count; idx++) {
            Microbe candidate = slots[idx];
            if (!candidate.isAlive()) {
                continue;
            }
            int energy = candidate.getEnergy();
            if (best == null || energy > maxEnergy) {
                best = candidate;
                maxEnergy = energy;
            }
        }

        return best;
    }

    public double averageEnergy() {
        int alive = countAlive();
        if (alive == 0) {
            return 0.0;
        }

        long energySum = 0;
        for (int idx = 0; idx < count; idx++) {
            if (slots[idx].isAlive()) {
                energySum += slots[idx].getEnergy();
            }
        }

        return (double) energySum / alive;
    }

    public int removeDead() {
        int writePos = 0;

        for (int readPos = 0; readPos < count; readPos++) {
            Microbe current = slots[readPos];
            if (current.isAlive()) {
                slots[writePos] = current;
                writePos++;
            }
        }

        int deadRemoved = count - writePos;

        for (int idx = writePos; idx < count; idx++) {
            slots[idx] = null;
        }

        count = writePos;
        return deadRemoved;
    }
    public void printReport() {
        System.out.println("=== " + label + " ===");
        System.out.println("Tick: " + tickNumber);
        System.out.println("Alive: " + countAlive());
        System.out.println("Count: " + count);
        System.out.println("Capacity: " + slots.length);

        int pos = 0;
        while (pos < count) {
            System.out.println(slots[pos]);
            pos++;
        }
    }

    @Override
    public String toString() {
        return label + " | Count: " + count + "/" + slots.length
                + " | Alive: " + countAlive()
                + " | Average energy: " + String.format("%.1f", averageEnergy());
    }
}
