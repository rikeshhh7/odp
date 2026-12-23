package workshop3;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        int[] scores = {2, 3, 4, 4, 5};

        System.out.println("--- Tasks 1-3: encapsulation, validation, immutability ---");
        XXXCompetitor x = new XXXCompetitor(1, new Name("John", "Smith"), "Beginner", "Nepal", scores);
        x.setCountry("UK");
        x.setLevel("Intermediate");
        System.out.println(x.getCompetitorID() + " " + x.getName() + " " + x.getCountry() + " " + x.getLevel());
        try {
            x.setLevel("Expert");
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        try {
            new XXXCompetitor(-1, x.getName(), "Beginner", "UK", scores);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        // x.getName().setFirstName("Jane");  // does not compile: Name has no setters

        System.out.println("--- Tasks 4, 5, 8: polymorphism and upcasting ---");
        XXXCompetitor c = new AdvancedCompetitor(2, new Name("Sara", "Khan"), "India", scores);
        System.out.printf("Subclass version: %.2f%n", c.getOverallScore());
        System.out.printf("Weighted: %.2f%n", c.getOverallScore(true));
        System.out.printf("Parent average: %.2f%n", x.getOverallScore());

        // Task 6: uncomment to see the compile error
        // x.competitorID = 10;

        System.out.println("--- Task 7: final method ---");
        new CompetitionRules().displayRules();

        System.out.println("--- Task 9: upcast reference ---");
        Competitor a = new ArcheryCompetitor("Asha", 4.2);
        System.out.println(a.getOverallScore());
        // a.shootArrow();  // does not compile: Competitor has no shootArrow()

        System.out.println("--- Task 10: ArrayList<Competitor> ---");
        List<Competitor> list = new ArrayList<>();
        list.add(a);
        list.add(new EsportsCompetitor("Tom", 3.8));
        list.add(new ShootingCompetitor("Lee", 4.5));
        for (Competitor comp : list) {
            System.out.println(comp.getFullDetails());
        }

        System.out.println("--- Task 11: downcasting ---");
        ((AdvancedCompetitor) c).extraTraining();

        System.out.println("--- Tasks 12, 13: instanceof ---");
        for (Competitor comp : list) {
            if (comp instanceof ArcheryCompetitor) {
                ((ArcheryCompetitor) comp).shootArrow();
            } else if (comp instanceof EsportsCompetitor) {
                EsportsCompetitor e = (EsportsCompetitor) comp;
                System.out.println(e.getName() + " plays " + e.getGamePlayed());
            } else if (comp instanceof ShootingCompetitor) {
                ((ShootingCompetitor) comp).reload();
            }
        }

        System.out.println("--- Task 14: ClassCastException ---");
        try {
            EsportsCompetitor wrong = (EsportsCompetitor) a;
            System.out.println(wrong.getGamePlayed());
        } catch (ClassCastException e) {
            System.out.println("Cannot cast: this object is an " + a.getClass().getSimpleName());
        }
    }
}
