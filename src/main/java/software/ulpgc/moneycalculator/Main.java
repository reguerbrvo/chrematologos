package software.ulpgc.moneycalculator;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import software.ulpgc.moneycalculator.io.CurrencyLoader;
import software.ulpgc.moneycalculator.io.WebServiceCurrencyLoader;
import software.ulpgc.moneycalculator.model.Currency;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;

public class Main {
d
    public static void main(String[] args) throws IOException {
        CurrencyLoader currencyLoader = new WebServiceCurrencyLoader();
        List<Currency> currencies = currencyLoader.loadAll();
        for (Currency currency : currencies) {
            System.out.println(currency);
        }


    }
}
