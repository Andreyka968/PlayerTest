package com.example;

public final class Config {
    private Config() {}
    public static String baseUrl() {
        String v = System.getProperty("app.url");
        return (v == null || v.isBlank()) ? "http://3.68.165.45" : v;
    }
}
