package org.example.notify;

import java.io.PrintStream;

public abstract class Notification implements Sendable {
    private static int nextId = 1;
    private final int id;
    private String message;
    private Priority priority;

    public Notification() {
        this("empty", Priority.NORMAL);
    }

    public Notification(String message, Priority priority) {
        this.id = nextId++;
        this.message = message;
        this.priority = priority;
    }

    public int getId() {
        return this.id;
    }

    public String getMessage() {
        return this.message;
    }

    public Priority getPriority() {
        return this.priority;
    }

    @Override
    public abstract void send();

    public void send(String extra) {
        PrintStream out = System.out;
        out.println(this + " " + extra);
    }

    @Override
    public String toString() {
        return String.format("[ID %d] %s (priority: %s)",
                this.id, this.message, this.priority);
    }
}