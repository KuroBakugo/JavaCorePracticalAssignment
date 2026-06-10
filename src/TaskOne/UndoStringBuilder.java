package TaskOne;

import java.util.Arrays;

public class UndoStringBuilder {
    private StringBuilder sb;
    private History history;

    public UndoStringBuilder() {
        this.sb = new StringBuilder();
        this.history = new History();
        history.save(new Snapshot(""));
    }

    public UndoStringBuilder(String str) {
        this.sb = new StringBuilder(str);
        this.history = new History();
        history.save(new Snapshot(str));
    }

    private void save() {
        history.save(new Snapshot(sb.toString()));
    }

    public void undo() {
        Snapshot prev = history.previous();
        if (prev != null) {
            history.undo();
            sb = new StringBuilder(prev.getState());
        }
    }

    // Основные методы
    public UndoStringBuilder append(String str) {
        save();
        sb.append(str);
        return this;
    }

    public UndoStringBuilder append(char c) {
        save();
        sb.append(c);
        return this;
    }

    public UndoStringBuilder insert(int i, String s) {
        save();
        sb.insert(i, s);
        return this;
    }

    public UndoStringBuilder delete(int s, int e) {
        save();
        sb.delete(s, e);
        return this;
    }

    public UndoStringBuilder replace(int s, int e, String str) {
        save();
        sb.replace(s, e, str);
        return this;
    }

    public UndoStringBuilder reverse() {
        save();
        sb.reverse();
        return this;
    }

    @Override
    public String toString() {
        return sb.toString();
    }

    public int length() {
        return sb.length();
    }
}
