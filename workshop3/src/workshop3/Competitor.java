package workshop3;

public class Competitor {
    private final String name;
    private final double score;

    public Competitor(String name, double score) {
        this.name = name;
        this.score = score;
    }

    public String getName() { return name; }
    public double getOverallScore() { return score; }

    public String getFullDetails() {
        return name + ", score " + getOverallScore();
    }
}
