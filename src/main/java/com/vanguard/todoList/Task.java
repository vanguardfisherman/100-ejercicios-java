package com.vanguard.todoList;

import java.time.LocalDateTime;
import java.util.Objects;

public class Task {
    private final int id;
    private String title;
    private String notes;
    private boolean done;
    private final LocalDateTime createdAt;

    public Task(int id, String title, String notes) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("El título no puede estar vacío.");
        }
        this.id = id;
        this.title = title.trim();
        this.notes = notes == null ? "" : notes.trim();
        this.done = false;
        this.createdAt = LocalDateTime.now();
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getNotes() { return notes; }
    public boolean isDone() { return done; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty())
            throw new IllegalArgumentException("El título no puede estar vacío.");
        this.title = title.trim();
    }
    public void setNotes(String notes) { this.notes = notes == null ? "" : notes.trim(); }
    public void setDone(boolean done) { this.done = done; }

    @Override public String toString() {
        return String.format("[%s] #%d %s%s",
                (done ? "x" : " "), id, title,
                notes.isEmpty() ? "" : " — " + (notes.length() > 50 ? notes.substring(0, 50) + "…" : notes));
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Task)) return false;
        Task task = (Task) o;
        return id == task.id;
    }

    @Override public int hashCode() { return Objects.hash(id); }
}
