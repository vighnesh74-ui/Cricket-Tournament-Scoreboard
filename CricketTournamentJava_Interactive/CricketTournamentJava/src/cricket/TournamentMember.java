package cricket;

public abstract class TournamentMember {
    protected String name;

    public TournamentMember(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract void displayDetails();
}
