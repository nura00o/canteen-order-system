package com.example.cafeteria.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Data public class CreateCustomerReq { @NotBlank String name; @NotBlank String phoneNumber; }

