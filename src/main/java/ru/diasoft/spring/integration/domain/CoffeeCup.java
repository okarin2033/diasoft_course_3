package ru.diasoft.spring.integration.domain;

public record CoffeeCup(String variety, String roastLevel, String grindSize, int temperature) {
    @Override
    public String toString() {
        return "Hot Coffee Cup (" + variety + ", " + roastLevel + ", " + grindSize + ", " + temperature + "°C)";
    }
}
