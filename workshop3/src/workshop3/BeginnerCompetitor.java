package workshop3;

public class BeginnerCompetitor extends XXXCompetitor {
    public BeginnerCompetitor(int id, Name name, String country, int[] scores) {
        super(id, name, "Beginner", country, scores);
    }

    // Beginners: best single score
    @Override
    public double getOverallScore() {
        int best = 0;
        for (int s : getScores()) best = Math.max(best, s);
        return best;
    }
}
