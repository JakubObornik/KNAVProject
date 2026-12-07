package exercises.exercise1.patterns.builder;

/** Builder with efficient, lower-power defaults for an office computer. */
public final class OfficeComputerBuilder extends ComputerBuilder {

    public OfficeComputerBuilder() {
        super("Intel i5", "8 GB", "512 GB SSD", "Integrovaná grafika", "500 W", "Vzduchové chlazení");
    }
}
