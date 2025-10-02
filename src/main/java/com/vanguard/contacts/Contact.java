package com.vanguard.contacts;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

public class Contact {
    private final int id;
    private String name;
    private String phone;   // opcional
    private String email;   // opcional
    private String notes;   // opcional
    private LocalDate birthday; // opcional
    private boolean favorite;
    private final LocalDateTime createdAt;

    public Contact(int id, String name, String phone, String email, String notes, LocalDate birthday) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.id = id;
        setName(name);
        setPhone(phone);
        setEmail(email);
        setNotes(notes);
        setBirthday(birthday);
        this.favorite = false;
        this.createdAt = LocalDateTime.now();
    }

    // ---- Getters ----
    public int getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public String getNotes() { return notes; }
    public LocalDate getBirthday() { return birthday; }
    public boolean isFavorite() { return favorite; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    // ---- Setters con validación (encapsulación) ----
    public void setName(String name) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        this.name = name.trim();
    }

    public void setPhone(String phone) {
        if (phone == null || phone.isBlank()) { this.phone = ""; return; }
        String p = phone.trim();
        if (!p.matches("[0-9+()\\-\\s]{7,20}")) {
            throw new IllegalArgumentException("Teléfono inválido (usa dígitos y +()- ).");
        }
        this.phone = p;
    }

    public void setEmail(String email) {
        if (email == null || email.isBlank()) { this.email = ""; return; }
        String e = email.trim();
        if (!e.matches("^[\\w.%+-]+@[\\w.-]+\\.[A-Za-z]{2,}$")) {
            throw new IllegalArgumentException("Correo inválido.");
        }
        this.email = e;
    }

    public void setNotes(String notes) { this.notes = (notes == null) ? "" : notes.trim(); }

    public void setBirthday(LocalDate birthday) { this.birthday = birthday; }

    public void setFavorite(boolean favorite) { this.favorite = favorite; }

    // ---- Util ----
    @Override public String toString() {
        String star = favorite ? "★" : " ";
        String bday = birthday == null ? "" : (" | Cumple: " + birthday);
        String tel = phone == null || phone.isBlank() ? "" : (" | Tel: " + phone);
        String mail = email == null || email.isBlank() ? "" : (" | Email: " + email);
        String nte = notes == null || notes.isBlank() ? "" : (" | " + (notes.length() > 40 ? notes.substring(0,40)+"…" : notes));
        return String.format("[%s] #%d %s%s%s%s%s", star, id, name, tel, mail, bday, nte);
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Contact)) return false;
        Contact c = (Contact) o;
        return id == c.id;
    }

    @Override public int hashCode() { return Objects.hash(id); }
}
