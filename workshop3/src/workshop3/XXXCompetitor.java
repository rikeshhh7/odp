package workshop3;

public class XXXCompetitor {
    private final int competitorID;   // task 6
    private Name name;
    private String level;
    private String country;
    private int[] scores;

    public XXXCompetitor(int competitorID, Name name, String level, String country, int[] scores) {
        if (competitorID < 0) {
            throw new IllegalArgumentException("competitorID cannot be negative");
        }
        this.competitorID = competitorID;
        setName(name);
        setLevel(level);
        setCountry(country);
        setScores(scores);
    }

    public int getCompetitorID() { return competitorID; }
    public Name getName()        { return name; }
    public String getLevel()     { return level; }
    public String getCountry()   { return country; }
    public int[] getScores()     { return scores.clone(); }

    // No setCompetitorID: a final field cannot be reassigned

    public final void setName(Name name) { this.name = name; }

    public final void setLevel(String level) {
        if (!"Beginner".equals(level) && !"Intermediate".equals(level) && !"Advanced".equals(level)) {
            throw new IllegalArgumentException("level must be Beginner, Intermediate or Advanced");
        }
        this.level = level;
    }

    public final void setCountry(String country) { this.country = country; }

    public final void setScores(int[] scores) { this.scores = scores.clone(); }

    // Default: simple average
    public double getOverallScore() {
        if (scores.length == 0) return 0;
        double total = 0;
        for (int s : scores) total += s;
        return total / scores.length;
    }

    // Overload: weighted = true multiplies each score by a weight based on level
    public double getOverallScore(boolean weighted) {
        double total = 0, totalWeight = 0;
        for (int i = 0; i < scores.length; i++) {
            double weight = 1;
            // later rounds count for more at higher levels
            if (weighted && level.equals("Intermediate")) weight = 1 + 0.1 * i;
            if (weighted && level.equals("Advanced")) weight = 1 + 0.2 * i;
            total += scores[i] * weight;
            totalWeight += weight;
        }
        return totalWeight == 0 ? 0 : total / totalWeight;
    }
}
