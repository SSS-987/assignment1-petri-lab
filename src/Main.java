public class Main {
    public static void main(String[] args) {
        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input -> " + invalid);
        System.out.println();

        PetriDish dish = new PetriDish("Dish A", 12);
        dish.add(invalid);
        dish.add(new Microbe("Sandugash", "E.coli", 70, 1.0));
        dish.add(new Microbe("Albina", "Lactobacillus", 65, 1.5));
        dish.add(new Microbe("Salbina", "Salmonella", 60, 2.0));
        dish.add(new Microbe("Malina", "Amoeba", 40, 3.0));
        dish.add(new Microbe("Alina", "E.coli", 55, 0.5));

        dish.printReport();
        System.out.println();

        for (int t = 1; t <= 8; t++) {
            if (t <= 3) {
                dish.feedAll(20);
            }
            int born = dish.tick();
            int cleaned = dish.removeDead();
            System.out.println("Born: " + born + ", Removed dead: " + cleaned);
            dish.printReport();
            System.out.println();
        }

        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}