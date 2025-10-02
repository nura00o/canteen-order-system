package com.example.cafeteria.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data public class CreateMenuItemReq { @NotBlank String name; @NotNull @DecimalMin("0.0") BigDecimal price; }
