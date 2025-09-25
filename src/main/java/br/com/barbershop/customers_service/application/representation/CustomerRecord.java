package br.com.barbershop.customers_service.application.representation;

import br.com.barbershop.customers_service.domain.CustomerEntity;

import java.util.UUID;

public record CustomerRecord(
        UUID id,
        String customerName,
        String customerEmail,
        String customerAge
) {
    public static CustomerRecord toModel(CustomerEntity entity) {
        return new CustomerRecord(
                entity.getId(), entity.getCustomerName(), entity.getCustomerEmail(), entity.getCustomerAge()
        );
    }
}
