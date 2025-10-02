package com.vanguard.contacts;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class ContactsApp {

    private static final ContactsService svc = new ContactsService();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n=== Agenda de contactos (ArrayList, CRUD) ===");

        while (true) {
            System.out.println("""
                1) Listar contactos
                2) Agregar
                3) Buscar (nombre/teléfono/email)
                4) Editar nombre
                5) Editar teléfono
                6) Editar email
                7) Editar notas
                8) Editar cumpleaños (yyyy-MM-dd / vacío para quitar)
                9) Marcar/Desmarcar favorito
                10) Listar favoritos
                11) Eliminar
                0) Salir
                """);
            System.out.print("Elige: ");
            String op = sc.nextLine().trim();

            try {
                switch (op) {
                    case "1"  -> printList(svc.listAll());
                    case "2"  -> doAdd(sc);
                    case "3"  -> doSearch(sc);
                    case "4"  -> doEditName(sc);
                    case "5"  -> doEditPhone(sc);
                    case "6"  -> doEditEmail(sc);
                    case "7"  -> doEditNotes(sc);
                    case "8"  -> doEditBirthday(sc);
                    case "9"  -> doToggleFav(sc);
                    case "10" -> printList(svc.listFavorites());
                    case "11" -> doDelete(sc);
                    case "0"  -> { System.out.println("Bye!"); sc.close(); return; }
                    default   -> System.out.println("Opción inválida.");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
            System.out.println();
        }
    }

    // ---- Acciones ----
    private static void doAdd(Scanner sc) {
        System.out.print("Nombre*: ");  String name = sc.nextLine();
        System.out.print("Teléfono: "); String phone = sc.nextLine();
        System.out.print("Email: ");    String email = sc.nextLine();
        System.out.print("Notas: ");    String notes = sc.nextLine();
        LocalDate bday = readDateOrNull(sc, "Cumple (yyyy-MM-dd, vacío = ninguno): ");

        var c = svc.add(name, phone, email, notes, bday);
        System.out.println("Agregado: " + c);
    }

    private static void doSearch(Scanner sc) {
        System.out.print("Buscar: ");
        printList(svc.search(sc.nextLine()));
    }

    private static void doEditName(Scanner sc) {
        int id = readInt(sc, "ID: ");
        System.out.print("Nuevo nombre*: ");
        System.out.println(svc.updateName(id, sc.nextLine()) ? "OK" : "No existe ese ID.");
    }

    private static void doEditPhone(Scanner sc) {
        int id = readInt(sc, "ID: ");
        System.out.print("Nuevo teléfono: ");
        System.out.println(svc.updatePhone(id, sc.nextLine()) ? "OK" : "No existe ese ID.");
    }

    private static void doEditEmail(Scanner sc) {
        int id = readInt(sc, "ID: ");
        System.out.print("Nuevo email: ");
        System.out.println(svc.updateEmail(id, sc.nextLine()) ? "OK" : "No existe ese ID.");
    }

    private static void doEditNotes(Scanner sc) {
        int id = readInt(sc, "ID: ");
        System.out.print("Nuevas notas: ");
        System.out.println(svc.updateNotes(id, sc.nextLine()) ? "OK" : "No existe ese ID.");
    }

    private static void doEditBirthday(Scanner sc) {
        int id = readInt(sc, "ID: ");
        LocalDate bday = readDateOrNull(sc, "Cumple (yyyy-MM-dd, vacío = ninguno): ");
        System.out.println(svc.updateBirthday(id, bday) ? "OK" : "No existe ese ID.");
    }

    private static void doToggleFav(Scanner sc) {
        int id = readInt(sc, "ID: ");
        System.out.println(svc.toggleFavorite(id) ? "OK" : "No existe ese ID.");
    }

    private static void doDelete(Scanner sc) {
        int id = readInt(sc, "ID: ");
        System.out.println(svc.delete(id) ? "Eliminado." : "No existe ese ID.");
    }

    // ---- Util ----
    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try { return Integer.parseInt(line); }
            catch (NumberFormatException e) { System.out.println("Ingresa un número válido."); }
        }
    }

    private static LocalDate readDateOrNull(Scanner sc, String prompt) {
        System.out.print(prompt);
        String s = sc.nextLine().trim();
        if (s.isEmpty()) return null;
        try { return LocalDate.parse(s); }
        catch (DateTimeParseException e) { throw new IllegalArgumentException("Fecha inválida (usa yyyy-MM-dd)."); }
    }

    private static void printList(List<Contact> list) {
        if (list.isEmpty()) { System.out.println("(sin contactos)"); return; }
        for (Contact c : list) System.out.println(c);
    }
}
