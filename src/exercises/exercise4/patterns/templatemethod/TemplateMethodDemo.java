package exercises.exercise4.patterns.templatemethod;

import java.util.List;

/** Mines data from documents of different formats through one fixed algorithm skeleton. */
public final class TemplateMethodDemo {

    private TemplateMethodDemo() {
    }

    public static void run() {
        List<DataMiner> miners = List.of(new DocDataMiner(), new CsvDataMiner(), new PdfDataMiner());
        for (DataMiner miner : miners) miner.mine("report");
    }

    private abstract static class DataMiner {

        /** Template method: the step order is fixed and subclasses cannot change it. */
        final void mine(String path) {
            openFile(path);
            String data = extractData();
            hookBeforeReport();
            sendReport(data);
        }

        // Abstract steps: every format provides its own implementation.
        abstract void openFile(String path);
        abstract String extractData();

        // Hook: optional step with an empty default.
        void hookBeforeReport() {
        }

        // Concrete step: shared by all formats.
        void sendReport(String data) {
            System.out.println("  Report: " + data.split(",").length + " values (" + data + ")");
        }
    }

    private static final class DocDataMiner extends DataMiner {
        void openFile(String path) { System.out.println("Opening " + path + ".doc"); }
        String extractData() { return "sales,costs,profit"; }
    }

    private static final class CsvDataMiner extends DataMiner {
        void openFile(String path) { System.out.println("Opening " + path + ".csv"); }
        String extractData() { return "north,south,east,west"; }
        void hookBeforeReport() { System.out.println("  Hook: extra step only for CSV"); }
    }

    private static final class PdfDataMiner extends DataMiner {
        void openFile(String path) { System.out.println("Opening " + path + ".pdf"); }
        String extractData() { return "page1,page2"; }
    }
}
