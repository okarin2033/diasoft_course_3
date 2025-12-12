package ru.diasoft.spring.integration.service;

import org.springframework.stereotype.Service;

@Service
//Заглушка реального сервиса связи с кофемашиной
public class CoffeeMachineHardware {

    public void turnOnPeeler() {
        System.out.println("\u001B[33m[HARDWARE] >> PEELER_MOTOR: ON\u001B[0m");
        simulateHardwareLag(500);
        System.out.println("\u001B[33m[HARDWARE] >> PEELER_MOTOR: OFF\u001B[0m");
    }

    public void roast(String intensity) {
        System.out.println("\u001B[31m[HARDWARE] >> HEATER: ON (Mode: " + intensity + ")\u001B[0m");
        System.out.println("\u001B[31m[HARDWARE] >> DRUM: ROTATING\u001B[0m");
        simulateHardwareLag(1000);
        System.out.println("\u001B[31m[HARDWARE] >> HEATER: OFF\u001B[0m");
    }

    public void grind(String mode) {
        System.out.println("\u001B[35m[HARDWARE] >> GRINDER: SET_MODE=" + mode + "\u001B[0m");
        System.out.println("\u001B[35m[HARDWARE] >> GRINDER: START\u001B[0m");
        simulateHardwareLag(700);
        System.out.println("\u001B[35m[HARDWARE] >> GRINDER: STOP\u001B[0m");
    }

    public void pourWater(int temperature) {
        System.out.println("\u001B[36m[HARDWARE] >> PUMP: ON\u001B[0m");
        System.out.println("\u001B[36m[HARDWARE] >> BOILER: TARGET=" + temperature + "C\u001B[0m");
        simulateHardwareLag(800);
        System.out.println("\u001B[36m[HARDWARE] >> VALVE: OPEN\u001B[0m");
    }

    private void simulateHardwareLag(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
