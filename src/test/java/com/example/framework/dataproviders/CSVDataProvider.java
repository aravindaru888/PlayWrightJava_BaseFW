package com.example.framework.dataproviders;

import com.opencsv.CSVReader;
import org.testng.annotations.DataProvider;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class CSVDataProvider {

    @DataProvider(name = "csv")
    public static Object[][] csvDataProvider() throws Exception {
        return readCsvFromResource("/testdata/sample.csv");
    }

    private static Object[][] readCsvFromResource(String resourcePath) throws Exception {
        try (InputStream is = CSVDataProvider.class.getResourceAsStream(resourcePath)) {
            if (is == null) {
                throw new IllegalArgumentException("CSV resource not found: " + resourcePath);
            }
            try (CSVReader reader = new CSVReader(new InputStreamReader(is))) {
                List<String[]> all = reader.readAll();
                // Skip header if present
                int start = 0;
                if (all.size() > 0 && isHeader(all.get(0))) start = 1;
                List<Object[]> rows = new ArrayList<>();
                for (int i = start; i < all.size(); i++) {
                    rows.add(new Object[]{all.get(i)});
                }
                Object[][] arr = new Object[rows.size()][1];
                for (int i = 0; i < rows.size(); i++) arr[i] = rows.get(i);
                return arr;
            }
        }
    }

    private static boolean isHeader(String[] row) {
        // naive header check
        for (String c : row) {
            if (c.matches("(?i).*name.*") || c.matches("(?i).*url.*")) return true;
        }
        return false;
    }
}