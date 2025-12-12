package ru.diasoft.spring.integration.domain;

public record RoastedBean(String variety, String roastLevel) {
    @Override
    public String toString() {
        return "Roasted Bean (" + variety + ", " + roastLevel + ")";
    }
}
