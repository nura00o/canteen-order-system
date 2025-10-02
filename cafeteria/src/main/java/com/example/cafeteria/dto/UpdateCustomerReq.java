package com.example.cafeteria.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data public class UpdateCustomerReq { @NotBlank String name; @NotBlank String phoneNumber; }
