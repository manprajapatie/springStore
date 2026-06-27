package com.store.spring.dto;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class OrderRequest {

    @NotBlank(message = "Customer Name is required")
    private String customerName;

    @NotBlank(message = "Customer Email is required")
    @Email(message = "Enter a Valid Email")
    private String customerEmail;

    @Valid
    @NotEmpty(message = "Order Must contain atleast 1 item")
    private List<OrderItemRequest> items;
}
