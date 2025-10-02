package com.vanguard.contacts;

import java.time.LocalDate;
import java.util.*;

public class ContactsService {
    private final List<Contact> contacts = new ArrayList<>();
    private int nextId = 1;

    // ---- CREATE ----
    public Contact add(String name, String phone, String email, String notes, LocalDate birthday) {
        Contact c = new Contact(nextId++, name, phone, email, notes, birthday);
        contacts.add(c);
        return c;
    }

    // ---- READ ----
    public List<Contact> listAll() {
        // orden alfabético por nombre
        List<Contact> out = new ArrayList<>(contacts);
        out.sort(Comparator.comparing(Contact::getName, String.CASE_INSENSITIVE_ORDER));
        return out;
    }

    public Optional<Contact> findById(int id) {
        for (Contact c : contacts) if (c.getId() == id) return Optional.of(c);
        return Optional.empty();
    }

    public List<Contact> search(String query) {
        String q = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        if (q.isEmpty()) return listAll();
        List<Contact> out = new ArrayList<>();
        for (Contact c : contacts) {
            if (c.getName().toLowerCase(Locale.ROOT).contains(q)
                    || (!c.getPhone().isBlank() && c.getPhone().toLowerCase(Locale.ROOT).contains(q))
                    || (!c.getEmail().isBlank() && c.getEmail().toLowerCase(Locale.ROOT).contains(q))) {
                out.add(c);
            }
        }
        out.sort(Comparator.comparing(Contact::getName, String.CASE_INSENSITIVE_ORDER));
        return out;
    }

    public List<Contact> listFavorites() {
        List<Contact> out = new ArrayList<>();
        for (Contact c : contacts) if (c.isFavorite()) out.add(c);
        out.sort(Comparator.comparing(Contact::getName, String.CASE_INSENSITIVE_ORDER));
        return out;
    }

    // ---- UPDATE ----
    public boolean updateName(int id, String name) {
        var opt = findById(id); if (opt.isEmpty()) return false;
        opt.get().setName(name); return true;
    }
    public boolean updatePhone(int id, String phone) {
        var opt = findById(id); if (opt.isEmpty()) return false;
        opt.get().setPhone(phone); return true;
    }
    public boolean updateEmail(int id, String email) {
        var opt = findById(id); if (opt.isEmpty()) return false;
        opt.get().setEmail(email); return true;
    }
    public boolean updateNotes(int id, String notes) {
        var opt = findById(id); if (opt.isEmpty()) return false;
        opt.get().setNotes(notes); return true;
    }
    public boolean updateBirthday(int id, LocalDate birthday) {
        var opt = findById(id); if (opt.isEmpty()) return false;
        opt.get().setBirthday(birthday); return true;
    }
    public boolean toggleFavorite(int id) {
        var opt = findById(id); if (opt.isEmpty()) return false;
        opt.get().setFavorite(!opt.get().isFavorite()); return true;
    }

    // ---- DELETE ----
    public boolean delete(int id) {
        return contacts.removeIf(c -> c.getId() == id);
    }
}
