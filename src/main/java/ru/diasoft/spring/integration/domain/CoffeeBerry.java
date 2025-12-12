package ru.diasoft.spring.integration.domain;

public record CoffeeBerry(String variety) {
    @Override
    public String toString() {
        return "Coffee Berry (" + variety + ")";
    }
}
