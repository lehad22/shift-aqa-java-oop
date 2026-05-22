package homework21;

public class Autobot extends Transformer implements Action {
    private String teamName;
    private final String eyeColor;
    private boolean kindness;

    public Autobot(String name, String teamName) {
        super(name);
        this.teamName = teamName;
        this.eyeColor = "blue";
        this.kindness = true;
    }

    public String getTeamName() {
        return teamName;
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

    @Override
    public void fire() {
        System.out.println(name + " is firing");
    }

    @Override
    public void charge() {
        System.out.println(name + " is charging");
    }

    @Override
    public void transform() {
        System.out.println(name + " is transforming into a vehicle");
    }

    @Override
    public String toString() {
        return "Autobot{" +
                "name='" + name + '\'' +
                ", teamName='" + teamName + '\'' +
                ", eyeColor='" + eyeColor + '\'' +
                ", kindness=" + kindness +
                '}';
    }
}