package homework21;

public class Main {
    public static void main(String[] args) {
        Autobot autobot = new Autobot("Optimus Prime", "Autobots");
        Decepticon decepticon = new Decepticon("Megatron", "Decepticons");

        autobot.run();
        autobot.fire();
        autobot.charge();
        autobot.transform();

        decepticon.run();
        decepticon.fire();
        decepticon.charge();
        decepticon.transform();
    }
}
