package ru.diasoft.spring.integration;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import ru.diasoft.spring.integration.domain.CoffeeBerry;
import ru.diasoft.spring.integration.domain.CoffeeCup;
import ru.diasoft.spring.integration.gateway.CoffeeMachine;

@SpringBootApplication
public class SpringIntegrationApp {

    public static void main(String[] args) {
        SpringApplication.run(SpringIntegrationApp.class, args);
    }

    @Bean
    public CommandLineRunner run(CoffeeMachine coffeeMachine) {
        return args -> {
            System.out.println("Application started. Ready to brew coffee.");
            
            CoffeeBerry berry = new CoffeeBerry("Arabica");
            System.out.println("Putting " + berry + " into the machine.");
            
            CoffeeCup cup = coffeeMachine.brew(berry);
            
            System.out.println("Finished! Enjoy your " + cup);
        };
    }
}
