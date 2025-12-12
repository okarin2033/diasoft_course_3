package ru.diasoft.spring.integration.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.annotation.IntegrationComponentScan;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.config.EnableIntegration;
import org.springframework.integration.dsl.IntegrationFlow;
import org.springframework.messaging.MessageChannel;
import ru.diasoft.spring.integration.domain.*;
import ru.diasoft.spring.integration.service.CoffeeMachineHardware;

@Configuration
@EnableIntegration
@IntegrationComponentScan("ru.diasoft.spring.integration.gateway")
public class IntegrationConfig {

    @Bean
    public MessageChannel berryChannel() {
        return new DirectChannel();
    }

    @Bean
    public MessageChannel coffeeChannel() {
        return new DirectChannel();
    }

    @Bean
    public MessageChannel roastingChannel() {
        return new DirectChannel();
    }

    @Bean
    public IntegrationFlow mainFlow(CoffeeMachineHardware hardware) {
        return IntegrationFlow.from("berryChannel")
                .handle((p, h) -> {
                    System.out.println("Processing berry: " + p);
                    return p;
                })
                .transform(CoffeeBerry.class, source -> {
                    System.out.println("--- Step 1: Peeling ---");
                    hardware.turnOnPeeler();
                    return new GreenBean(source.variety());
                })
                .gateway("roastingChannel")
                .transform(RoastedBean.class, source -> {
                    System.out.println("--- Step 3: Grinding ---");
                    String grindSize = "DARK".equals(source.roastLevel()) ? "FINE" : "MEDIUM";
                    hardware.grind(grindSize);
                    return new GroundCoffee(source.variety(), source.roastLevel(), grindSize);
                })
                .transform(GroundCoffee.class, source -> {
                    System.out.println("--- Step 4: Brewing ---");
                    int temp = 95;
                    hardware.pourWater(temp);
                    return new CoffeeCup(source.variety(), source.roastLevel(), source.grindSize(), temp);
                })
                .channel("coffeeChannel")
                .get();
    }

    @Bean
    public IntegrationFlow roastingFlow(CoffeeMachineHardware hardware) {
        return IntegrationFlow.from("roastingChannel")
                .handle((p, h) -> {
                    System.out.println("--- Step 2: Roasting Subflow ---");
                    return p;
                })
                .transform(GreenBean.class, source -> {
                    String roastLevel = "Arabica".equalsIgnoreCase(source.variety()) ? "MEDIUM" : "DARK";
                    hardware.roast(roastLevel);
                    return new RoastedBean(source.variety(), roastLevel);
                })
                .get();
    }
}
