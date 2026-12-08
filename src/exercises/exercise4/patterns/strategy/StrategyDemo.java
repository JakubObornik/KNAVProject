package exercises.exercise4.patterns.strategy;

/** Swaps route-building algorithms in a navigator at runtime. */
public final class StrategyDemo {

    private StrategyDemo() {
    }

    public static void run() {
        Navigator navigator = new Navigator(new RoadStrategy());
        navigator.buildRoute("Station", "Airport");
        navigator.setStrategy(new WalkingStrategy());
        navigator.buildRoute("Station", "Airport");
        navigator.setStrategy(new PublicTransportStrategy());
        navigator.buildRoute("Station", "Airport");
    }

    private interface RouteStrategy {
        String buildRoute(String from, String to);
    }

    /** Context: prints the route without knowing which algorithm produced it. */
    private static final class Navigator {
        private RouteStrategy strategy;

        private Navigator(RouteStrategy strategy) { this.strategy = strategy; }
        void setStrategy(RouteStrategy strategy) { this.strategy = strategy; }
        void buildRoute(String from, String to) { System.out.println(strategy.buildRoute(from, to)); }
    }

    private static final class RoadStrategy implements RouteStrategy {
        public String buildRoute(String from, String to) { return "Car: " + from + " -> Highway D11 -> " + to; }
    }

    private static final class WalkingStrategy implements RouteStrategy {
        public String buildRoute(String from, String to) { return "Walk: " + from + " -> Park -> Old town -> " + to; }
    }

    private static final class PublicTransportStrategy implements RouteStrategy {
        public String buildRoute(String from, String to) { return "Bus: " + from + " -> Bus 119 -> " + to; }
    }
}
