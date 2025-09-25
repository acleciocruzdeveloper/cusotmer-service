package br.com.barbershop.customers_service.infraestructure;

import br.com.barbershop.customers_service.domain.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ICustomerRepository extends JpaRepository<CustomerEntity, String> {

    Optional<CustomerEntity> findByCustomerEmail(String email);

    List<CustomerEntity> findByCustomerNameContainingIgnoreCase(String name);
}
