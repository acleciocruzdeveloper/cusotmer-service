package br.com.barbershop.customers_service.domain;

import br.com.barbershop.customers_service.application.representation.CustomerRecord;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.util.UUID;

@Data
@Entity
@NoArgsConstructor
@Table(name = "customers", schema = "customer_service")
public class CustomerEntity implements Serializable {
    @Serial
    private static final long serialVersionUID = 8438460267500154944L;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "full_name")
    private String customerName;
    @Column(name = "email")
    private String customerEmail;
    @Column(name = "age")
    private String customerAge;

    public CustomerEntity(String customerName, String customerEmail, String customerAge) {
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.customerAge = customerAge;
    }

    public static CustomerEntity convert(CustomerRecord request) {
        return new CustomerEntity(
                request.customerName(), request.customerEmail(), request.customerAge()
        );
    }
}
