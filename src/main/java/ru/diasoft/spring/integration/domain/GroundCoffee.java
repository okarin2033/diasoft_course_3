package ru.diasoft.spring.integration.domain;

public record GroundCoffee(String variety, String roastLevel, String grindSize) {
    @Override
    public String toString() {
        return "Ground Coffee (" + variety + ", " + roastLevel + ", " + grindSize + ")";
    }
}
