package homework21;

import java.util.ArrayList;
import java.util.List;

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

        List<Transformer> transformers = new ArrayList<>();
        transformers.add(autobot);
        transformers.add(decepticon);

        System.out.println("Transformers list:");
        for (Transformer transformer : transformers) {
            System.out.println(transformer);
        }
    }
}
