public class Main {
    public static void main(String[] args) {
        Microbe brokenMicrobe = new Microbe("", "E.coli", 500, -3.0);
        System.out.println("Invalid microbe check: " + brokenMicrobe);

        PetriDish labDish = new PetriDish("Damir's Lab", 12);
        labDish.add(brokenMicrobe);

        Microbe[] specimens = {
                new Microbe("Damir", "Bacteria", 90, 1.5),
                new Microbe("Horus", "Amoeba", 60, 2.5),
                new Microbe("Magnus", "Virus", 85, 2.0),
                new Microbe("5opka", "Paramecium", 75, 1.2),
                new Microbe("Skeleton", "Bacteria", 50, 3.0),
                new Microbe("Regular dude", "Amoeba", 12, 2.0)
        };
    }
}