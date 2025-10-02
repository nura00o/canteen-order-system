package com.example.cafeteria.web;

import com.example.cafeteria.dto.CreateOrderReq;
import com.example.cafeteria.dto.OrderResp;
import com.example.cafeteria.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/orders") @RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @GetMapping public List<OrderResp> list() { return orderService.listOrders(); }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public OrderResp create(@Valid @RequestBody CreateOrderReq req) { return orderService.createOrder(req); }
}
