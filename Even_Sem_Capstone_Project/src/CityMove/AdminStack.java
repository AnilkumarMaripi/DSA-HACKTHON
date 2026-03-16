import java.util.Stack;

/*
AdminStack
DSA: Stack (LIFO)

Purpose:
Store admin operations and allow undo
*/

public class AdminStack {

    // Private access ensures the stack can't be modified outside these methods
    private Stack<String> history;

    public AdminStack() {
        this.history = new Stack<>();
    }

    // Record admin action (Push)
    public void recordAction(String action) {
        history.push(action);
        System.out.println("Admin Action Recorded: " + action);
    }

    // Show admin history (Peek/Iterate)
    public void showHistory() {
        if (history.isEmpty()) {
            System.out.println("No admin operations yet.");
            return;
        }

        System.out.println("\nAdmin Operation History (Newest First):");
        // Iterating from top (size-1) to bottom (0) to show most recent first
        for (int i = history.size() - 1; i >= 0; i--) {
            System.out.println("- " + history.get(i));
        }
    }

    // Undo last operation (Pop)
    public String undo() {
        if (history.isEmpty()) {
            System.out.println("Nothing to undo.");
            return null;
        }

        String last = history.pop();
        System.out.println("Undoing Operation: " + last);
        return last;
    }
}