package exercises.exercise4.patterns.state;

/** Moves a document through Draft, Moderation, and Published states. */
public final class StateDemo {

    private StateDemo() {
    }

    public static void run() {
        Document document = new Document();
        document.publish();
        document.publish();
        document.publish();
    }

    private interface State {
        void publish(Document document);
        String name();
    }

    /** Context: delegates publish() to its current state object. */
    private static final class Document {
        private State state = new Draft();

        void changeState(State next) {
            System.out.println("  " + state.name() + " -> " + next.name());
            state = next;
        }

        void publish() {
            System.out.println("publish() in " + state.name());
            state.publish(this);
        }
    }

    private static final class Draft implements State {
        public void publish(Document document) { document.changeState(new Moderation()); }
        public String name() { return "Draft"; }
    }

    private static final class Moderation implements State {
        public void publish(Document document) { document.changeState(new Published()); }
        public String name() { return "Moderation"; }
    }

    private static final class Published implements State {
        public void publish(Document document) { System.out.println("  Already published, nothing happens"); }
        public String name() { return "Published"; }
    }
}
