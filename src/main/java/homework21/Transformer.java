package homework21;

public abstract class Transformer {
    protected String name;

    public Transformer(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public abstract void transform();
    @Override
    public String toString() {
        return "Transformer{name='" + getName() + "'}";
    }
}