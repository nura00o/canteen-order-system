package com.example.cafeteria.web;

import com.example.cafeteria.domain.Customer;
import com.example.cafeteria.dto.*;
import com.example.cafeteria.repo.CustomerRepository;
import com.example.cafeteria.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController @RequestMapping("/customers") @RequiredArgsConstructor
public class CustomerController {
    private final CustomerRepository repo;
    private final OrderService orderService;

    @GetMapping public List<Customer> list() { return repo.findAll(); }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Customer create(@Valid @RequestBody CreateCustomerReq req) {
        return repo.save(Customer.builder().name(req.getName()).phoneNumber(req.getPhoneNumber()).build());
    }

    @PutMapping("/{id}")
    public Customer update(@PathVariable Long id, @Valid @RequestBody UpdateCustomerReq req) {
        var c = repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        c.setName(req.getName()); c.setPhoneNumber(req.getPhoneNumber());
        return repo.save(c);
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { repo.deleteById(id); }

    @GetMapping("/{id}/orders")
    public List<OrderResp> ordersByCustomer(@PathVariable Long id) {
        if (!repo.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        return orderService.getOrdersByCustomer(id);
    }
}
