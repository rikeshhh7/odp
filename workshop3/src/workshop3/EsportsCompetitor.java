package workshop3;

public class EsportsCompetitor extends Competitor {
    public EsportsCompetitor(String name, double score) {
        super(name, score);
    }

    @Override
    public String getFullDetails() {
        return "Esports: " + super.getFullDetails();
    }

    public String getGamePlayed() {
        return "Chess Online";
    }
}
