package com.example.cafeteria.service;

import com.example.cafeteria.domain.*;
import com.example.cafeteria.dto.*;
import com.example.cafeteria.repo.*;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Service @RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepo;
    private final CustomerRepository customerRepo;
    private final MenuItemRepository menuItemRepo;

    @Transactional
    public OrderResp createOrder(CreateOrderReq req) {
        Customer customer = customerRepo.findById(req.getCustomerId())
                .orElseThrow(() -> new EntityNotFoundException("Customer not found"));

        var items = menuItemRepo.findAllById(req.getMenuItemIds());
        if (items.size() != req.getMenuItemIds().size())
            throw new EntityNotFoundException("Some menu items not found");

        BigDecimal total = items.stream().map(MenuItem::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Order order = Order.builder()
                .customer(customer)
                .menuItems(items)
                .totalPrice(total)
                .createdAt(Instant.now())
                .build();

        Order saved = orderRepo.save(order);
        return new OrderResp(
                saved.getId(),
                customer.getId(),
                items.stream().map(MenuItem::getId).toList(),
                saved.getTotalPrice(),
                saved.getCreatedAt()
        );
    }

    public List<OrderResp> listOrders() {
        return orderRepo.findAll(Sort.by(Sort.Direction.DESC, "createdAt")).stream()
                .map(o -> new OrderResp(
                        o.getId(),
                        o.getCustomer().getId(),
                        o.getMenuItems().stream().map(MenuItem::getId).toList(),
                        o.getTotalPrice(),
                        o.getCreatedAt()
                )).toList();
    }

    public List<OrderResp> getOrdersByCustomer(Long customerId) {
        return orderRepo.findByCustomerIdOrderByCreatedAtDesc(customerId).stream()
                .map(o -> new OrderResp(
                        o.getId(),
                        o.getCustomer().getId(),
                        o.getMenuItems().stream().map(MenuItem::getId).toList(),
                        o.getTotalPrice(),
                        o.getCreatedAt()
                )).toList();
    }
}
