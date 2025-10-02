package com.vanguard.todoList;

import java.util.List;
import java.util.Scanner;

public class ToDoApp {

    private static final ToDoService svc = new ToDoService();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n=== TO-DO CLI (ArrayList, CRUD en memoria) ===");

        while (true) {
            System.out.println("""
                1) Listar todas
                2) Agregar
                3) Marcar como hecha
                4) Marcar como pendiente
                5) Editar título
                6) Editar notas
                7) Eliminar
                8) Listar pendientes
                9) Listar hechas
                10) Limpiar todas las hechas
                0) Salir
                """);
            System.out.print("Elige: ");
            String op = sc.nextLine().trim();

            try {
                switch (op) {
                    case "1"  -> printList(svc.listAll());
                    case "2"  -> doAdd(sc);
                    case "3"  -> doDone(sc, true);
                    case "4"  -> doDone(sc, false);
                    case "5"  -> doEditTitle(sc);
                    case "6"  -> doEditNotes(sc);
                    case "7"  -> doDelete(sc);
                    case "8"  -> printList(svc.listByDone(false));
                    case "9"  -> printList(svc.listByDone(true));
                    case "10" -> {
                        int removed = svc.clearDone();
                        System.out.println("Hechas eliminadas: " + removed);
                    }
                    case "0" -> { System.out.println("Bye!"); sc.close(); return; }
                    default -> System.out.println("Opción inválida.");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
            System.out.println();
        }
    }

    // --- Acciones ---
    private static void doAdd(Scanner sc) {
        System.out.print("Título: ");
        String title = sc.nextLine();
        System.out.print("Notas (opcional): ");
        String notes = sc.nextLine();
        Task t = svc.add(title, notes);
        System.out.println("Agregada: " + t);
    }

    private static void doDone(Scanner sc, boolean done) {
        int id = readInt(sc, "ID: ");
        boolean ok = svc.setDone(id, done);
        System.out.println(ok ? "Actualizado." : "No existe ese ID.");
    }

    private static void doEditTitle(Scanner sc) {
        int id = readInt(sc, "ID: ");
        System.out.print("Nuevo título: ");
        String title = sc.nextLine();
        boolean ok = svc.updateTitle(id, title);
        System.out.println(ok ? "Actualizado." : "No existe ese ID.");
    }

    private static void doEditNotes(Scanner sc) {
        int id = readInt(sc, "ID: ");
        System.out.print("Nuevas notas: ");
        String notes = sc.nextLine();
        boolean ok = svc.updateNotes(id, notes);
        System.out.println(ok ? "Actualizado." : "No existe ese ID.");
    }

    private static void doDelete(Scanner sc) {
        int id = readInt(sc, "ID: ");
        boolean ok = svc.delete(id);
        System.out.println(ok ? "Eliminada." : "No existe ese ID.");
    }

    // --- Utilidades ---
    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try { return Integer.parseInt(line); }
            catch (NumberFormatException e) { System.out.println("Ingresa un número válido."); }
        }
    }

    private static void printList(List<Task> list) {
        if (list.isEmpty()) { System.out.println("(sin tareas)"); return; }
        for (Task t : list) System.out.println(t);
    }
}
