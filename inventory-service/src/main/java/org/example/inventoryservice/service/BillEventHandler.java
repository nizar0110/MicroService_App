package org.example.inventoryservice.service;

import org.example.inventoryservice.events.BillEvent;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.function.Consumer;

@Configuration
public class BillEventHandler {

    @Bean
    public Consumer<BillEvent> bill() {
        return event -> {
            System.out.println("---------------------------------");
            System.out.println("Consumed Bill Event: " + event);
            System.out.println("Updating Inventory for Bill ID: " + event.id());
            System.out.println("---------------------------------");
        };
    }
}
