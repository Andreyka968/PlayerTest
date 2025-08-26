package com.example;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

import java.util.logging.Logger;

public class BaseTest {
    protected final Logger log = Logger.getLogger(getClass().getName());

    @BeforeClass
    public void setupBase() {
        RestAssured.baseURI = Config.baseUrl();
        log.info("BaseURI = " + RestAssured.baseURI);
    }
}
