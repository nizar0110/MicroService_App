package org.example.billingservice.events;

import java.util.Date;

public record BillEvent(Long id, Date billingDate, Long customerId) {
}
