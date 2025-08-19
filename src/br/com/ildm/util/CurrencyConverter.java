package br.com.ildm.util;

import java.util.Map;

public class CurrencyConverter {

    public static double convert(double amount, String from, String to, Map<String, Double> rates) {
        if (!rates.containsKey(from) || !rates.containsKey(to)) {
            throw new IllegalArgumentException("Moeda de origem ou destino inválida!");
        }

        double rateFrom = rates.get(from);
        double rateTo = rates.get(to);

        return (amount / rateFrom) * rateTo;
    }
}

