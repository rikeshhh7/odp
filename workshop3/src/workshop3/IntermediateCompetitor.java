package workshop3;

import java.util.Arrays;

public class IntermediateCompetitor extends XXXCompetitor {
    public IntermediateCompetitor(int id, Name name, String country, int[] scores) {
        super(id, name, "Intermediate", country, scores);
    }

    // Intermediate: average after dropping the lowest score
    @Override
    public double getOverallScore() {
        int[] s = getScores();
        Arrays.sort(s);
        return Arrays.stream(s).skip(1).average().orElse(0);
    }
}
