package exercises.exercise1.patterns.builder;

/** Builder with performance-oriented defaults for a gaming computer. */
public final class GamingComputerBuilder extends ComputerBuilder {

    public GamingComputerBuilder() {
        super("AMD Ryzen 7", "32 GB", "1 TB SSD", "NVIDIA RTX 3080", "750 W", "Vodní chlazení");
    }
}
