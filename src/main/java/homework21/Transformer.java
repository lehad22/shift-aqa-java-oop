package homework21;

public class Transformer {
    private String name;

    public Transformer(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void run() {
        System.out.println(getName() + " is running");
    }
    public void fire() {
        System.out.println(getName() + " is firing");
    }
    public void charge() {
        System.out.println(getName() + " is charging");
    }
}
