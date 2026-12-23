package workshop3;

public class ShootingCompetitor extends Competitor {
    public ShootingCompetitor(String name, double score) {
        super(name, score);
    }

    @Override
    public String getFullDetails() {
        return "Shooting: " + super.getFullDetails();
    }

    public void reload() {
        System.out.println(getName() + " reloads");
    }
}
