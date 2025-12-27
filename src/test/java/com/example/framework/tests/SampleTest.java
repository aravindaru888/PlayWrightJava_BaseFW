package com.example.framework.tests;

import com.example.framework.BaseTest;
import com.example.framework.pages.HomePage;
import com.example.framework.dataproviders.CSVDataProvider;
import com.example.framework.dataproviders.JSONDataProvider;
import com.fasterxml.jackson.databind.JsonNode;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.example.framework.listeners.AllureTestListener;

@Listeners({AllureTestListener.class})
public class SampleTest extends BaseTest {

    @Test(description = "Simple smoke test")
    public void homePageLoads() {
        HomePage home = new HomePage(page());
        Assert.assertTrue(home.isLoaded(), "Home page should be loaded");
        //page().pause(); // browser stays open

    }

    @Test(dataProvider = "csv", dataProviderClass = CSVDataProvider.class, description = "CSV-driven test")
    public void csvDrivenTest(String[] row) {
        // Example: if CSV has url in column0
        String url = row[0];
        HomePage home = new HomePage(page());
        home.open(url);
        Assert.assertTrue(home.isLoaded());
    }

    @Test(dataProvider = "json", dataProviderClass = JSONDataProvider.class, description = "JSON-driven test")
    public void jsonDrivenTest(JsonNode node) {
        String url = node.path("url").asText();
        HomePage home = new HomePage(page());
        home.open(url);
        Assert.assertTrue(home.isLoaded());
    }
}