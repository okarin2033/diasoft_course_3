package ru.diasoft.spring.integration.domain;

public record GreenBean(String variety) {
    @Override
    public String toString() {
        return "Green Bean (" + variety + ")";
    }
}
