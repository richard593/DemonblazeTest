package com.demoblaze.automation.stepdefinitions;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "classpath:features",
        glue = "com.demoblaze.automation.stepdefinitions",
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public class CompraIT {
}