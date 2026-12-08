package exercises.exercise4.patterns.memento;

import java.util.ArrayDeque;
import java.util.Deque;

/** Saves and restores editor snapshots so text changes can be undone. */
public final class MementoDemo {

    private MementoDemo() {
    }

    public static void run() {
        Editor editor = new Editor();
        History history = new History();

        editor.type("Design");
        history.push(editor.save());
        editor.type(" patterns");
        history.push(editor.save());
        editor.type(" are fun");
        System.out.println("Current: " + editor.getText());

        editor.restore(history.pop());
        System.out.println("Undo:    " + editor.getText());
        editor.restore(history.pop());
        System.out.println("Undo:    " + editor.getText());
    }

    /** Originator: creates snapshots of its state and restores itself from them. */
    private static final class Editor {
        private String text = "";

        void type(String value) { text += value; }
        String getText() { return text; }
        Memento save() { return new Memento(text); }
        void restore(Memento memento) { text = memento.text; }

        /** Memento: immutable snapshot nested in Editor, so only Editor can create and read it. */
        static final class Memento {
            private final String text;

            private Memento(String text) { this.text = text; }
        }
    }

    /** Caretaker: keeps snapshots for undo but never looks inside them. */
    private static final class History {
        private final Deque<Editor.Memento> mementos = new ArrayDeque<>();

        void push(Editor.Memento memento) { mementos.push(memento); }
        Editor.Memento pop() { return mementos.pop(); }
    }
}
