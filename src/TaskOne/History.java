package TaskOne;

import java.util.Stack;

public class History {
    private Stack<Snapshot> stack = new Stack<>();

    public void save(Snapshot s) {
        stack.push(s);
    }

    public Snapshot previous() {
        return stack.size() > 1 ? stack.get(stack.size() - 2) : null;
    }

    public void undo() {
        if (stack.size() > 1) stack.pop();
    }
}
