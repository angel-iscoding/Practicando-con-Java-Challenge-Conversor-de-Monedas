package Controller;

import Service.ExchangeService;
import Utilities.CurrencyFormatter;

import java.util.Scanner;

public class ExchangeController {
    private final ExchangeService exchangeService;
    private final Scanner scanner;

    public ExchangeController () {
        this.exchangeService = new ExchangeService();
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        boolean continuar = true;

        System.out.println("💱 CONVERSOR DE MONEDAS 💰");

        while (continuar) {
            System.out.println("\n--- Nueva Conversión ---");

            try {
                System.out.print("Moneda origen (ej. USD): ");
                String from = scanner.nextLine().toUpperCase().trim();

                System.out.print("Moneda destino (ej. COP): ");
                String to = scanner.nextLine().toUpperCase().trim();

                System.out.print("Cantidad a convertir: ");
                double amount = Double.parseDouble(scanner.nextLine());

                double result = exchangeService.convertCurrency(from, to, amount);
                System.out.printf("\nResultado: %s %s = %s %s%n",
                        CurrencyFormatter.format(amount),
                        from,
                        CurrencyFormatter.format(result),
                        to);

            } catch (NumberFormatException e) {
                System.err.println("Error: Ingrese una cantidad válida.");
                continue;
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
                continue;
            }

            System.out.print("\n¿Desea realizar otra conversión? (S/N): ");
            String opcion = scanner.nextLine().trim().toUpperCase();

            if (!opcion.equals("S")) {
                continuar = false;
                System.out.println("\n¡Gracias por usar el conversor!");
            }
        }
        scanner.close();
    }
}
