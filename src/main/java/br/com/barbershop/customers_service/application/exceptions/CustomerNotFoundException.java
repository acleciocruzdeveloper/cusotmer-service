package br.com.barbershop.customers_service.application.exceptions;

import java.io.Serial;

public class CustomerNotFoundException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 5865203823205904425L;

    public CustomerNotFoundException(String message) {
        super(message);
    }
}
