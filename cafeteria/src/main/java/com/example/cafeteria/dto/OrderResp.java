package com.example.cafeteria.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Data @AllArgsConstructor public class OrderResp {
    Long id; Long customerId; List<Long> menuItemIds; BigDecimal totalPrice; Instant createdAt;
}
