package com.example.cafeteria.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data public class CreateOrderReq {
    @NotNull Long customerId;
    @NotEmpty List<Long> menuItemIds;
}
