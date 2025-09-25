package br.com.barbershop.customers_service.application;

import br.com.barbershop.customers_service.application.exceptions.CustomerNotFoundException;
import br.com.barbershop.customers_service.application.representation.CustomerRecord;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/v1/customers")
@RequiredArgsConstructor
public class ClientsResource {

    private final CustomerService service;

    @GetMapping("/status")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<Map<String, String>> status() {
        Map<String, String> respone = new HashMap<>();
        respone.put("status", "customer service up!");
        return ResponseEntity.ok(respone);
    }

    @PostMapping
    public ResponseEntity<Void> saveClient(@RequestBody @Valid CustomerRecord request) {
        log.info("insert customer thread: {}", Thread.currentThread());
        service.insertCustomer(request);
        URI headerLocation = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .query("email={email}")
                .buildAndExpand(request.customerEmail())
                .toUri();
        return ResponseEntity.created(headerLocation).build();

    }

    @GetMapping(params = "email")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<CustomerRecord> getWithEmail(@RequestParam("email") String email) {
        log.info("query customer by email thread: {}", Thread.currentThread());
        return ResponseEntity.ok().body(service.getByEmail(email));
    }

    @GetMapping("/search")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<List<CustomerRecord>> getCustomerByName(@RequestParam(name = "name") String name) {
        log.info("query customer by name thread: {}", Thread.currentThread());
        return ResponseEntity.ok().body(service.getByName(name));
    }

}
