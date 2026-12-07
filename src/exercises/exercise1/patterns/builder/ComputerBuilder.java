package exercises.exercise1.patterns.builder;

/** Fluent steps for configuring and building a computer, shared by all concrete builders. */
public abstract class ComputerBuilder {

    private String processor;
    private String ram;
    private String storage;
    private String graphicsCard;
    private String powerSupply;
    private String coolingSystem;

    // Concrete builders only choose their default components.
    protected ComputerBuilder(String processor, String ram, String storage, String graphicsCard,
                              String powerSupply, String coolingSystem) {
        this.processor = processor;
        this.ram = ram;
        this.storage = storage;
        this.graphicsCard = graphicsCard;
        this.powerSupply = powerSupply;
        this.coolingSystem = coolingSystem;
    }

    public ComputerBuilder processor(String processor) {
        this.processor = requireText(processor, "processor");
        return this;
    }

    public ComputerBuilder ram(String ram) {
        this.ram = requireText(ram, "ram");
        return this;
    }

    public ComputerBuilder storage(String storage) {
        this.storage = requireText(storage, "storage");
        return this;
    }

    public ComputerBuilder graphicsCard(String graphicsCard) {
        this.graphicsCard = requireText(graphicsCard, "graphicsCard");
        return this;
    }

    public ComputerBuilder powerSupply(String powerSupply) {
        this.powerSupply = requireText(powerSupply, "powerSupply");
        return this;
    }

    public ComputerBuilder coolingSystem(String coolingSystem) {
        this.coolingSystem = requireText(coolingSystem, "coolingSystem");
        return this;
    }

    public Computer build() {
        return new Computer(processor, ram, storage, graphicsCard, powerSupply, coolingSystem);
    }

    private static String requireText(String value, String name) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(name + " must not be blank");
        }
        return value;
    }
}
