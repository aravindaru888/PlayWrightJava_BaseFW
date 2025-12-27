package com.example.framework.dataproviders;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.testng.annotations.DataProvider;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class JSONDataProvider {

    @DataProvider(name = "json")
    public static Object[][] jsonDataProvider() throws Exception {
        return readJsonArray("/testdata/sample.json");
    }

    private static Object[][] readJsonArray(String resourcePath) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        try (InputStream is = JSONDataProvider.class.getResourceAsStream(resourcePath)) {
            if (is == null) throw new IllegalArgumentException("JSON resource not found: " + resourcePath);
            JsonNode root = mapper.readTree(is);
            List<Object[]> rows = new ArrayList<>();
            if (root.isArray()) {
                Iterator<JsonNode> it = root.elements();
                while (it.hasNext()) {
                    JsonNode node = it.next();
                    rows.add(new Object[]{node});
                }
            } else {
                // single object
                rows.add(new Object[]{root});
            }
            Object[][] out = new Object[rows.size()][1];
            for (int i = 0; i < rows.size(); i++) out[i] = rows.get(i);
            return out;
        }
    }
}