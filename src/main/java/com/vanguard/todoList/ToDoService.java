package com.vanguard.todoList;

import java.util.*;

public class ToDoService {
    private final List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    public Task add(String title, String notes) {
        Task t = new Task(nextId++, title, notes);
        tasks.add(t);
        return t;
    }

    public List<Task> listAll() {
        return Collections.unmodifiableList(tasks);
    }

    public List<Task> listByDone(boolean done) {
        List<Task> out = new ArrayList<>();
        for (Task t : tasks) if (t.isDone() == done) out.add(t);
        return out;
    }

    public Optional<Task> findById(int id) {
        for (Task t : tasks) if (t.getId() == id) return Optional.of(t);
        return Optional.empty();
    }

    public boolean setDone(int id, boolean done) {
        var opt = findById(id);
        if (opt.isEmpty()) return false;
        opt.get().setDone(done);
        return true;
    }

    public boolean updateTitle(int id, String newTitle) {
        var opt = findById(id);
        if (opt.isEmpty()) return false;
        opt.get().setTitle(newTitle);
        return true;
    }

    public boolean updateNotes(int id, String newNotes) {
        var opt = findById(id);
        if (opt.isEmpty()) return false;
        opt.get().setNotes(newNotes);
        return true;
    }

    public boolean delete(int id) {
        return tasks.removeIf(t -> t.getId() == id);
    }

    public int clearDone() {
        int before = tasks.size();
        tasks.removeIf(Task::isDone);
        return before - tasks.size();
    }
}
