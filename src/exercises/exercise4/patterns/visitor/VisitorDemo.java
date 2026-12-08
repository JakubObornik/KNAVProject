package exercises.exercise4.patterns.visitor;

import java.util.List;

/** Adds XML export and statistics to geo nodes without putting that logic in the node classes. */
public final class VisitorDemo {

    private VisitorDemo() {
    }

    public static void run() {
        List<Node> graph = List.of(
                new City("Pardubice", 90_000),
                new Industry("Chemical plant", 3_500),
                new Sight("Pardubice Castle"));

        Visitor xml = new XmlExportVisitor();
        for (Node node : graph) node.accept(xml);

        StatisticsVisitor statistics = new StatisticsVisitor();
        for (Node node : graph) node.accept(statistics);
        System.out.println("People in graph: " + statistics.people());
    }

    /** The only change to node classes: accept() performs the double dispatch. */
    private interface Node {
        void accept(Visitor visitor);
    }

    private record City(String name, int population) implements Node {
        public void accept(Visitor visitor) { visitor.visitCity(this); }
    }

    private record Industry(String name, int employees) implements Node {
        public void accept(Visitor visitor) { visitor.visitIndustry(this); }
    }

    private record Sight(String name) implements Node {
        public void accept(Visitor visitor) { visitor.visitSight(this); }
    }

    private interface Visitor {
        void visitCity(City city);
        void visitIndustry(Industry industry);
        void visitSight(Sight sight);
    }

    private static final class XmlExportVisitor implements Visitor {
        public void visitCity(City city) {
            System.out.println("<city name=\"" + city.name() + "\" population=\"" + city.population() + "\"/>");
        }
        public void visitIndustry(Industry industry) {
            System.out.println("<industry name=\"" + industry.name() + "\" employees=\"" + industry.employees() + "\"/>");
        }
        public void visitSight(Sight sight) {
            System.out.println("<sight name=\"" + sight.name() + "\"/>");
        }
    }

    private static final class StatisticsVisitor implements Visitor {
        private int people;

        public void visitCity(City city) { people += city.population(); }
        public void visitIndustry(Industry industry) { people += industry.employees(); }
        public void visitSight(Sight sight) {
        }
        int people() { return people; }
    }
}
