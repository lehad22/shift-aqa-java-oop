package homework21;

public class Decepticon extends Transformer {
    private String teamName;
    private final String eyeColor;
    private boolean kindness;

    public Decepticon(String name, String teamName) {
        super(name);
        this.teamName = teamName;
        this.eyeColor = "red";
        this.kindness = false;
    }

    public String getTeamName() {
        return teamName;
    }
    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }
    public String getEyeColor() {
        return eyeColor;
    }
    public boolean isKindness() {
        return kindness;
    }
    public void setKindness(boolean kindness) {
        this.kindness = kindness;
    }
    public void transform() {
        System.out.println(getName() + " is transforming into ground transport, air transport, weapon or machinery");
    }
}