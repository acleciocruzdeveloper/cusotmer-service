package br.com.barbershop.customers_service.application;

import br.com.barbershop.customers_service.application.exceptions.CustomerNotFoundException;
import br.com.barbershop.customers_service.application.representation.CustomerRecord;
import br.com.barbershop.customers_service.domain.CustomerEntity;
import br.com.barbershop.customers_service.infraestructure.ICustomerRepository;
import jakarta.ws.rs.NotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerService {

    private final ICustomerRepository repository;

    @Transactional
    public void insertCustomer(CustomerRecord request) {
        CustomerEntity customer = repository.save(CustomerEntity.convert(request));
        CustomerRecord.toModel(customer);
    }

    public CustomerRecord getByEmail(String email) {
        CustomerEntity customerEntity = repository.findByCustomerEmail(email)
                .orElseThrow(() -> new CustomerNotFoundException("Customer with email: " + email + " Not Found"));
        return CustomerRecord.toModel(customerEntity);
    }

    public List<CustomerRecord> getByName(String name) {
        List<CustomerRecord> customerRecords = repository.findByCustomerNameContainingIgnoreCase(name)
                .stream()
                .map(CustomerRecord::toModel)
                .toList();
        if (customerRecords.isEmpty()) {
            throw new CustomerNotFoundException("No customers found with name: " + name);
        }
        return customerRecords;
    }
}
