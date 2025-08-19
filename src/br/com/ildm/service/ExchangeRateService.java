package br.com.ildm.service;

import br.com.ildm.api.ExchangeRateClient;
import br.com.ildm.model.ExchangeRateResponse;
import com.google.gson.Gson;

public class ExchangeRateService {

    private final ExchangeRateClient client;
    private final Gson gson;

    public ExchangeRateService() {
        this.client = new ExchangeRateClient();
        this.gson = new Gson();
    }

    public ExchangeRateResponse getExchangeRates(String baseCurrency) throws Exception {
        String json = client.fetchRates(baseCurrency);
        return gson.fromJson(json, ExchangeRateResponse.class);
    }
}
