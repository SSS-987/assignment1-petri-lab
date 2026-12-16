public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {
        // Normal cases
        Microbe m1 = new Microbe("Bob", "E.coli", 90, 2.0);
        check("normal constructor sets fields", m1.getName().equals("Bob") && m1.getEnergy() == 90);
        check("metabolism rounds up correctly", new Microbe("A", "B", 50, 1.5).metabolism() == 5);
        Microbe child = m1.divide();
        check("divide splits energy and sets gen 2", child != null && m1.getEnergy() == 45 && child.getGeneration() == 2 && child.getName().equals("Bob-g2"));
        PetriDish d1 = new PetriDish("Lab", 5);
        d1.add(m1);
        d1.add(child);
        check("averageEnergy calculates living mean", d1.averageEnergy() == 45.0);

        // Boundary cases
        Microbe zeroEnergy = new Microbe("Zero", "E.coli", 0, 0.5);
        check("energy 0 is alive before live()", zeroEnergy.isAlive() && zeroEnergy.getSize() == 0.5);
        zeroEnergy.live();
        check("live kills microbe at 0 energy", !zeroEnergy.isAlive() && zeroEnergy.getEnergy() == 0);
        Microbe exactDivide = new Microbe("Edge", "E.coli", 80, 10.0);
        check("canDivide is true at exactly 80", exactDivide.canDivide() && exactDivide.getSize() == 10.0);
        exactDivide.eat(100);
        check("energy is capped at 100", exactDivide.getEnergy() == 100);

        // Invalid cases
        Microbe bad = new Microbe("   ", null, -10, Double.NaN);
        check("invalid constructor uses defaults", bad.getName().equals("microbe") && bad.getSpecies().equals("unknown") && bad.getEnergy() == 50 && bad.getSize() == 1.0);
        check("setName rejects blank string", !bad.setName("") && bad.getName().equals("microbe"));
        check("setSize rejects out of bounds and NaN", !bad.setSize(10.1) && !bad.setSize(Double.NaN));
        bad.eat(Integer.MAX_VALUE);
        check("eat prevents int overflow", bad.getEnergy() == 100);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}