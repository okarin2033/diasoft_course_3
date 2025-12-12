package ru.diasoft.spring.integration.gateway;

import org.springframework.integration.annotation.Gateway;
import org.springframework.integration.annotation.MessagingGateway;
import ru.diasoft.spring.integration.domain.CoffeeBerry;
import ru.diasoft.spring.integration.domain.CoffeeCup;

@MessagingGateway
public interface CoffeeMachine {

    @Gateway(requestChannel = "berryChannel", replyChannel = "coffeeChannel")
    CoffeeCup brew(CoffeeBerry berry);
}
