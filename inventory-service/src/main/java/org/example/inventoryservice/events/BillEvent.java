package org.example.inventoryservice.events;

import java.util.Date;

public record BillEvent(Long id, Date billingDate, Long customerId) {
}
