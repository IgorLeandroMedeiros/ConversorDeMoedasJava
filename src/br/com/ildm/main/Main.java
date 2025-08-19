package br.com.ildm.main;

import br.com.ildm.service.ExchangeRateService;
import br.com.ildm.model.ExchangeRateResponse;
import br.com.ildm.util.CurrencyConverter;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            ExchangeRateService service = new ExchangeRateService();
            ExchangeRateResponse response = service.getExchangeRates("BRL");

            String[] selectedCurrencies = {"ARS", "BOB", "BRL", "CLP", "COP", "USD"};
            Map<String, Double> filteredRates = new HashMap<>();

            for (String code : selectedCurrencies) {
                if (response.getConversion_rates().containsKey(code)) {
                    filteredRates.put(code, response.getConversion_rates().get(code));
                }
            }

            Scanner scanner = new Scanner(System.in);
            boolean running = true;

            while (running) {
                System.out.println("\n=== Conversor de Moedas ===");
                for (int i = 0; i < selectedCurrencies.length; i++) {
                    System.out.printf("%d) %s%n", i + 1, selectedCurrencies[i]);
                }
                System.out.println("0) Sair");

                System.out.print("Escolha a moeda de origem: ");
                int fromIndex = scanner.nextInt();
                if (fromIndex == 0) break;

                System.out.print("Escolha a moeda de destino: ");
                int toIndex = scanner.nextInt();
                if (toIndex == 0) break;

                System.out.print("Digite o valor: ");
                double amount = scanner.nextDouble();

                String from = selectedCurrencies[fromIndex - 1];
                String to = selectedCurrencies[toIndex - 1];

                double converted = CurrencyConverter.convert(amount, from, to, filteredRates);
                System.out.printf("%.2f %s = %.2f %s%n", amount, from, converted, to);
            }

            System.out.println("Programa encerrado.");

        } catch (Exception e) {
            System.out.println("Ocorreu um erro ao buscar as taxas de câmbio: " + e.getMessage());
        }
    }
}
