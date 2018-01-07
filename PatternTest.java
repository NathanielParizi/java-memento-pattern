public class PatternTest extends MementoExample {
    public static void main(String[] args) throws Exception {
        Editor e = new Editor();
        Editor.Snapshot empty = e.save();
        e.replace("one"); Editor.Snapshot one = e.save();
        e.replace("two"); e.restore(empty); assert e.read().isEmpty();
        e.restore(one); assert e.read().equals("one");
        System.out.println("Tests passed");
    }
}
