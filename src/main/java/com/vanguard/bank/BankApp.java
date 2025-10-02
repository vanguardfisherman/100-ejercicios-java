package com.vanguard.bank;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class BankApp {

    private static final BankService bank = new BankService();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n=== Banco simple (OOP, BigDecimal) ===");

        while (true) {
            System.out.println("""
                1) Listar cuentas
                2) Crear cuenta
                3) Buscar por titular
                4) Depositar
                5) Giro (retiro)
                6) Transferir
                7) Detalle de cuenta
                8) Eliminar cuenta (saldo = 0)
                0) Salir
                """);
            System.out.print("Elige: ");
            String op = sc.nextLine().trim();

            try {
                switch (op) {
                    case "1" -> printList(bank.listAll());
                    case "2" -> doCreate(sc);
                    case "3" -> doSearch(sc);
                    case "4" -> doDeposit(sc);
                    case "5" -> doWithdraw(sc);
                    case "6" -> doTransfer(sc);
                    case "7" -> doDetail(sc);
                    case "8" -> doDelete(sc);
                    case "0" -> { System.out.println("Bye!"); sc.close(); return; }
                    default -> System.out.println("Opción inválida.");
                }
            } catch (IllegalArgumentException | IllegalStateException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
            System.out.println();
        }
    }

    // --- Acciones ---
    private static void doCreate(Scanner sc) {
        System.out.print("Titular: ");
        String owner = sc.nextLine();
        AccountType type = readType(sc, "Tipo (1=CHECKING, 2=SAVINGS): ");
        Account a = bank.create(owner, type);
        System.out.println("Creada: " + a);
    }

    private static void doSearch(Scanner sc) {
        System.out.print("Buscar por titular: ");
        printList(bank.searchByOwner(sc.nextLine()));
    }

    private static void doDeposit(Scanner sc) {
        int id = readInt(sc, "ID cuenta: ");
        BigDecimal amt = readMoney(sc, "Monto a depositar: ");
        bank.deposit(id, amt);
        System.out.println("Depósito OK.");
    }

    private static void doWithdraw(Scanner sc) {
        int id = readInt(sc, "ID cuenta: ");
        BigDecimal amt = readMoney(sc, "Monto a retirar: ");
        bank.withdraw(id, amt);
        System.out.println("Giro OK.");
    }

    private static void doTransfer(Scanner sc) {
        int from = readInt(sc, "ID origen: ");
        int to   = readInt(sc, "ID destino: ");
        BigDecimal amt = readMoney(sc, "Monto a transferir: ");
        bank.transfer(from, to, amt);
        System.out.println("Transferencia OK.");
    }

    private static void doDetail(Scanner sc) {
        int id = readInt(sc, "ID cuenta: ");
        var accOpt = bank.findById(id);
        System.out.println(accOpt.map(Object::toString).orElse("No existe ese ID."));
    }

    private static void doDelete(Scanner sc) {
        int id = readInt(sc, "ID cuenta: ");
        boolean ok = bank.deleteIfZero(id);
        System.out.println(ok ? "Cuenta eliminada." : "No existe ese ID.");
    }

    // --- Util ---
    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try { return Integer.parseInt(line); }
            catch (NumberFormatException e) { System.out.println("Número inválido."); }
        }
    }

    private static BigDecimal readMoney(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim().replace(",", ".");
            try {
                BigDecimal x = new BigDecimal(s);
                if (x.signum() <= 0) { System.out.println("Debe ser > 0."); continue; }
                return x;
            } catch (NumberFormatException e) {
                System.out.println("Monto inválido. Ej: 123.45");
            }
        }
    }

    private static AccountType readType(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            switch (s) {
                case "1": return AccountType.CHECKING;
                case "2": return AccountType.SAVINGS;
                default: System.out.println("Opción inválida.");
            }
        }
    }

    private static void printList(List<Account> list) {
        if (list.isEmpty()) { System.out.println("(sin cuentas)"); return; }
        for (Account a : list) System.out.println(a);
    }
}
