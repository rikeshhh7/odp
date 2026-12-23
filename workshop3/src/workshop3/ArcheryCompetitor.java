package workshop3;

public class ArcheryCompetitor extends Competitor {
    public ArcheryCompetitor(String name, double score) {
        super(name, score);
    }

    @Override
    public String getFullDetails() {
        return "Archery: " + super.getFullDetails();
    }

    public void shootArrow() {
        System.out.println(getName() + " shoots an arrow");
    }
}
