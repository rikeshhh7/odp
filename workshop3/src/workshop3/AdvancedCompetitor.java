package workshop3;

import java.util.Arrays;

public class AdvancedCompetitor extends XXXCompetitor {
    public AdvancedCompetitor(int id, Name name, String country, int[] scores) {
        super(id, name, "Advanced", country, scores);
    }

    // Advanced: average after dropping the lowest and highest scores
    @Override
    public double getOverallScore() {
        int[] s = getScores();
        Arrays.sort(s);
        return Arrays.stream(s, 1, Math.max(1, s.length - 1)).average().orElse(0);
    }

    public void extraTraining() {
        System.out.println(getName() + " is doing extra training");
    }
}
