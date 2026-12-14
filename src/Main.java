public class Main {
    public static void main(String[] args) {
        Microbe bob = new Microbe("Bob", "E.coli", 90, 1.0);
        Microbe d = bob.divide();
        System.out.println(bob);
        System.out.println(d);
    }
}