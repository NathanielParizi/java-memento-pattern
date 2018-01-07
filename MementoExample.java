public class MementoExample {
    static class Editor {
        static final class Snapshot {
            private final String text;
            private Snapshot(String text) { this.text = text; }
        }
        private String text = "";
        void replace(String value) { text = value; }
        String read() { return text; }
        Snapshot save() { return new Snapshot(text); }
        void restore(Snapshot snapshot) { text = snapshot.text; }
    }

    public static void main(String[] args) throws Exception {
        Editor e = new Editor();
        e.replace("Draft");
        Editor.Snapshot saved = e.save();
        e.replace("Revision"); e.restore(saved);
        System.out.println(e.read());
    }
}
